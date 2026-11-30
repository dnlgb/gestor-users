import { HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AuthService } from '../services/auth.service';

export const authInterceptor: HttpInterceptorFn = (request, next) => {
  const auth = inject(AuthService);
  const router = inject(Router);
  const isAuthRequest = request.url.includes('/api/auth/');
  //obtenemos el token guardado
  const token = isAuthRequest ? null : auth.getToken();
  const authorizedRequest = token //se crea una copia de la peticion con el encabezqado auth
    ? request.clone({ setHeaders: { Authorization: `Bearer ${token}` } })
    : request;

  return next(authorizedRequest).pipe(
    catchError((error: unknown) => {
    //si el back responde 401 elimina y redirige al log
      if (error instanceof HttpErrorResponse && error.status === 401 && token) {
        auth.logout();
        void router.navigate(['/login'], { queryParams: { session: 'expired' } });
      }
      return throwError(() => error);
    })
  );
};
