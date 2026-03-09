# 🚀 ForoHub - Challenge Backend Alura

Este es un proyecto de API RESTful para un foro de discusión, desarrollado como parte del Challenge Backend de Alura Latam. La aplicación permite a los usuarios gestionar tópicos (crear, listar, actualizar y eliminar) con un sistema de seguridad robusto.

## 🛠️ Tecnologías Utilizadas

* **Java 21**
* **Spring Boot 3**
* **Spring Security** (Autenticación y Autorización)
* **Token JWT (JSON Web Token)** para manejo de sesiones Stateless
* **MySQL** (Base de datos relacional)
* **Flyway** (Migraciones de base de datos)
* **Hibernate / Spring Data JPA**
* **Lombok**

## ⚙️ Funcionalidades (Endpoints)

La API cuenta con las siguientes rutas principales protegidas por JWT:

* `POST /login`: Autenticación de usuario y generación de Token.
* `POST /topicos`: Creación de un nuevo tópico.
* `GET /topicos`: Listado paginado de todos los tópicos.
* `GET /topicos/{id}`: Detalle de un tópico específico.
* `PUT /topicos/{id}`: Actualización de un tópico existente.
* `DELETE /topicos/{id}`: Eliminación de un tópico.

## 🚀 Cómo ejecutar el proyecto localmente

1. Clona este repositorio.
2. Crea una base de datos en MySQL llamada `forohub_db`.
3. Configura tus variables de entorno en tu IDE o en el archivo `application.properties`:
    * `DB_USER` (tu usuario de DB)
    * `DB_PASSWORD` (tu contraseña de DB)
    * `JWT_SECRET` (tu clave secreta para los tokens)
4. Ejecuta la aplicación. Flyway creará las tablas automáticamente.