# Sistema de Gestión de Oficina

Aplicación web desarrollada con Node.js, Express y PostgreSQL que permite la autenticación de usuarios mediante una pantalla de Login y acceso a un Dashboard.

## Tecnologías Utilizadas

### Backend

* Node.js
* Express
* PostgreSQL
* bcrypt
* cors

### Frontend

* HTML5
* CSS3
* JavaScript

## Estructura del Proyecto

```text
gestion-oficina/

├── server.js
├── db.js
├── package.json
│
└── public/
    ├── login.html
    ├── dashboard.html
    ├── css/
    ├── js/
    └── img/
```

## Instalación

### Crear el proyecto

```bash
mkdir gestion-oficina
cd gestion-oficina
```

### Inicializar Node.js

```bash
npm init -y
```

### Instalar dependencias

```bash
npm install express pg bcrypt cors
npm install nodemon --save-dev
```

## Configuración de la Base de Datos

Editar el archivo `db.js` con los datos de conexión:

```javascript
const { Pool } = require("pg");

const pool = new Pool({
    host: "localhost",
    port: 5432,
    user: "postgres",
    password: "123456",
    database: "oficina"
});

module.exports = pool;
```

## Configuración de package.json

```json
"scripts": {
  "start": "node server.js",
  "dev": "nodemon server.js"
}
```

## Ejecutar el Proyecto

Modo desarrollo:

```bash
npm run dev
```

Modo normal:

```bash
node server.js
```

## Acceso al Sistema

Abrir en el navegador:

```text
http://localhost:3000/login.html
```

## Flujo de Autenticación

1. El usuario ingresa usuario y contraseña.
2. Express recibe la solicitud de autenticación.
3. PostgreSQL consulta el usuario registrado.
4. bcrypt valida la contraseña almacenada.
5. Si las credenciales son correctas, se permite el acceso.
6. Se redirige al Dashboard.
7. Si las credenciales son incorrectas, se muestra un mensaje de error.

## Funcionalidades Actuales

* Login de usuarios.
* Validación de credenciales con PostgreSQL.
* Contraseñas protegidas con BCrypt.
* Dashboard principal.
* Cierre de sesión.

## Autor

Proyecto académico desarrollado con Node.js, Express y PostgreSQL.
