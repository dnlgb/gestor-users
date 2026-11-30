export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  nombre: string;
  email: string;
  password: string;
}

export interface LoginResponse {
  token: string;
  tipo: string;
}

export interface UserProfile {
  id: number;
  nombre: string;
  email: string;
}
