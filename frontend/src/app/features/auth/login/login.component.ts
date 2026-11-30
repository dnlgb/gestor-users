import { Component, inject, signal } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { apiErrorMessage } from '../../../core/utils/api-error';

@Component({
  selector: 'app-login',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: '../auth-shell.css'
})
export class LoginComponent {
  private readonly formBuilder = inject(FormBuilder);
  private readonly auth = inject(AuthService);
  private readonly router = inject(Router);
  private readonly route = inject(ActivatedRoute);

  readonly form = this.formBuilder.nonNullable.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(6)]]
  });
  readonly loading = signal(false);
  readonly errorMessage = signal('');
  readonly notice = this.route.snapshot.queryParamMap.has('registered')
    ? 'Tu cuenta está lista. Inicia sesión para continuar.'
    : this.route.snapshot.queryParamMap.has('session')
      ? 'Tu sesión venció. Ingresa de nuevo para continuar.'
      : '';

  submit(): void {
    this.errorMessage.set('');
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.loading.set(true);
    this.auth.login(this.form.getRawValue()).subscribe({
      next: () => void this.router.navigate(['/profile']),
      error: (error: unknown) => {
        this.errorMessage.set(apiErrorMessage(error, 'No pudimos iniciar sesión. Revisa tus datos e inténtalo de nuevo.'));
        this.loading.set(false);
      }
    });
  }
}
