export function apiErrorMessage(error: unknown, fallback: string): string {
  if (typeof error !== 'object' || error === null || !('error' in error)) {
    return fallback;
  }

  const body: unknown = error.error;
  if (typeof body === 'object' && body !== null) {
    if ('mensaje' in body && typeof body.mensaje === 'string') return body.mensaje;
    if ('message' in body && typeof body.message === 'string') return body.message;
  }

  return fallback;
}
