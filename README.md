# Gestión de Usuarios

Aplicación web desarrollada como prueba técnica para practicar el desarrollo Full Stack. Permite registrar usuarios, iniciar sesión y consultar la información del usuario autenticado.

El proyecto utiliza Angular para el frontend, Spring Boot para el backend y SQL Server para almacenar los datos.

## Tecnologías utilizadas

| Área | Tecnología |
|---|---|
| Backend | Java 21 |
| Backend | Spring Boot 4.2.0 |
| Backend | Spring Security |
| Backend | Spring Data JPA |
| Backend | JWT (JJWT 0.12.6) |
| Backend | Maven |
| Frontend | Angular 20 |
| Frontend | TypeScript |
| Frontend | HttpClient |
| Base de datos | Microsoft SQL Server |

## Funcionalidades

- Registro de nuevos usuarios.
- Inicio de sesión con correo y contraseña.
- Contraseñas protegidas mediante BCrypt.
- Generación y validación de tokens JWT.
- Consulta del perfil del usuario autenticado.
- Protección de la ruta del perfil.
- Cierre de sesión.

## Estructura del proyecto

El proyecto está organizado de la siguiente manera:

```text
gestion-users/
├── database/
│   └── script.sql
├── frontend/
│   ├── src/app/
│   │   ├── core/
│   │   │   ├── guards/
│   │   │   ├── interceptors/
│   │   │   └── services/
│   │   ├── features/
│   │   │   ├── auth/
│   │   │   └── profile/
│   │   ├── app.config.ts
│   │   └── app.routes.ts
│   ├── proxy.conf.json
│   └── package.json
├── src/main/java/com/prueba/gestion_users/
│   ├── config/
│   ├── controller/
│   ├── dto/
│   ├── entity/
│   ├── repository/
│   └── service/
├── run-backend.sh
├── mvnw
└── pom.xml
```

### Organización del backend

- **controller:** contiene los endpoints de registro, login y consulta del perfil.
- **service:** contiene la lógica para registrar usuarios, iniciar sesión y trabajar con los JWT.
- **repository:** permite consultar y guardar usuarios en la base de datos.
- **entity:** contiene la entidad User que representa a los usuarios.
- **dto:** contiene los objetos utilizados para recibir y enviar información.
- **config:** contiene la configuración de seguridad y el filtro JWT.

### Organización del frontend

- **core/services:** contiene los servicios que se comunican con el backend.
- **core/guards:** protege la ruta del perfil.
- **core/interceptors:** agrega el token JWT a las peticiones que lo necesitan.
- **features:** contiene las pantallas de login, registro y perfil.
- **app.routes.ts:** define las rutas de la aplicación.

## Base de datos

Se utiliza Microsoft SQL Server con una base de datos llamada `gestion_usuarios`.

Primero, crea la base de datos:

```sql
CREATE DATABASE gestion_usuarios;
GO
```

Después, ejecuta el archivo `database/script.sql` para crear la tabla `usuarios`.

La tabla contiene los siguientes campos:

| Campo | Descripción |
|---|---|
| id | Identificador del usuario |
| nombre | Nombre del usuario |
| email | Correo electrónico |
| password | Contraseña almacenada mediante hash BCrypt |

**Nota:** si la tabla ya existe, no es necesario ejecutar nuevamente el script. Hibernate también está configurado para actualizar el esquema al iniciar la aplicación.

## Configuración del proyecto

Para ejecutar el backend es necesario configurar las variables de conexión a SQL Server y la clave utilizada para firmar los JWT.

En la raíz del proyecto, crea un archivo `.env` tomando como referencia `.env.example`.

Las variables necesarias son:

```env
DB_URL=jdbc:sqlserver://localhost:1433;databaseName=gestion_usuarios;encrypt=true;trustServerCertificate=true
DB_USERNAME=tu_usuario
DB_PASSWORD=tu_contraseña
JWT_SECRET=tu_clave_secreta
```

Los valores anteriores son ejemplos de configuración. Debes utilizar los datos de tu propia instalación de SQL Server y una clave secreta adecuada.

El archivo `.env` no debe subirse al repositorio.

## Ejecución

### 1. Backend

Requisitos: Java 21 y acceso a SQL Server.

Desde la raíz del proyecto, ejecuta:

```bash
./run-backend.sh
```

Este script carga las variables del archivo `.env` e inicia Spring Boot.

El backend estará disponible en:

`http://localhost:8080`

### 2. Frontend

Se necesita Node.js y npm.

Abre otra terminal y ejecuta:

```bash
cd frontend
npm install
npm start
```

El frontend estará disponible en:

`http://localhost:4200`

Durante el desarrollo, Angular utiliza `proxy.conf.json` para enviar las peticiones `/api` al backend.

## Endpoints principales

La API cuenta con tres endpoints principales:

| Método | Endpoint | Acceso |
|---|---|---|
| POST | `/api/auth/register` | Público |
| POST | `/api/auth/login` | Público |
| GET | `/api/users/profile` | Requiere autenticación |

### Registro

Permite crear un nuevo usuario.

**Solicitud:**

```json
{
  "nombre": "Ana Pérez",
  "email": "ana@example.com",
  "password": "123456"
}
```

Si el registro es exitoso, devuelve los datos del usuario sin incluir la contraseña.

### Login

Permite iniciar sesión utilizando el correo y la contraseña registrados.

**Solicitud:**

```json
{
  "email": "ana@example.com",
  "password": "123456"
}
```

Si las credenciales son correctas, el backend devuelve un token JWT.

### Consultar perfil

Permite consultar la información del usuario que inició sesión.

Para acceder se debe enviar el token en el encabezado de la petición:

```text
Authorization: Bearer TU_TOKEN
```

Si el token es válido, se devuelve el identificador, nombre y correo del usuario.

## Seguridad y validaciones

- Las contraseñas se almacenan utilizando BCrypt.
- El backend genera un JWT cuando el usuario inicia sesión.
- Las rutas de registro y login son públicas.
- La consulta del perfil requiere un token válido.
- Se validan los campos obligatorios y el formato del correo.
- La contraseña debe tener como mínimo seis caracteres.
- El frontend utiliza un guard para controlar el acceso a la pantalla del perfil.
- El interceptor agrega el token a las peticiones y gestiona las respuestas de autenticación no válida.
- El token se guarda en `localStorage` y se elimina al cerrar sesión.

## Estado del proyecto

Durante el desarrollo se realizaron las siguientes comprobaciones:

- Compilación del frontend con `npm run build`.
- Verificación de TypeScript con `npx tsc --noEmit -p tsconfig.app.json`.
- Validaciones de los formularios de registro y login.
- Comprobación del mensaje mostrado cuando las credenciales son incorrectas.
- Comprobación de la redirección al login cuando se intenta acceder al perfil sin un token.

Estas comprobaciones no representan una prueba completa de todos los escenarios. No se realizaron pruebas automatizadas de extremo a extremo con una cuenta autenticada.

