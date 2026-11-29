# Gestión de Usuarios

Aplicación web para el registro, inicio de sesión y consulta de información de usuarios.

## Tecnologías utilizadas
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT
- SQL Server
- Maven

## Funcionalidades

- Registro de usuarios.
- Inicio de sesión.
- Encriptación de contraseñas con BCrypt.
- Generación y validación de tokens JWT.
- Consulta del perfil mediante una ruta protegida.
- Validación de datos y manejo de errores.

## Base de datos

El proyecto utiliza SQL Server.

Para crear la tabla de usuarios, ejecutar el archivo:

`database/script.sql`

## Configuración

Configurar las siguientes variables de entorno antes de ejecutar el proyecto:

- DB_URL
- DB_USERNAME
- DB_PASSWORD
- JWT_SECRET

Puedes tomar como referencia el archivo `.env.example`.

## Ejecución

1. Clonar el repositorio.
2. Configurar las variables de entorno.
3. Verificar que SQL Server esté funcionando.
4. Abrir el proyecto.
5. Ejecutar `GestionUsersApplication`.

El backend estará disponible en:

`http://localhost:8080`

## Endpoints principales

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/auth/register` | Registrar usuario |
| POST | `/api/auth/login` | Iniciar sesión |
| GET | `/api/users/profile` | Consultar perfil |

El endpoint del perfil requiere un token JWT válido.