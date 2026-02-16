# Frases Célebres API

API REST desarrollada con Spring Boot para la gestión de frases célebres, autores y categorías.

## Requisitos

*   **Java**: JDK 17 o superior.
*   **Gradle**: Herramienta de construcción y gestión de dependencias.
*   **PostgreSQL**: Base de datos relacional.

## Puesta en marcha

### 1. Configuración de Base de Datos
El proyecto conecta a una base de datos PostgreSQL. Asegúrate de que el servicio esté corriendo y coincida con la configuración en `application.properties`:

*   **URL**: `jdbc:postgresql://localhost:5433/frases_celebres`
*   **Base de datos**: `frases_celebres`
*   **Puerto**: `5433`
*   **Usuario**: `root`
*   **Contraseña**: `test`

### 2. Ejecución
Para iniciar la aplicación, ejecuta el siguiente comando en la raíz del proyecto:

```bash
./gradlew bootRun
```

La aplicación se iniciará en el puerto **8085**.

## Capturas llamadas 

![Get frase por id](./imgs/Captura%20de%20pantalla%202026-02-16%20215854.png)

![Get frases](./imgs/Captura%20de%20pantalla%202026-02-16%20220258.png)

![Get categoria por id](./imgs/Captura%20de%20pantalla%202026-02-16%20220438.png)

## Usuarios y Contraseñas

Al iniciar la aplicación (perfil `dev`), se cargan automáticamente los siguientes usuarios para pruebas:

| Rol | Usuario | Contraseña | Descripción |
| :--- | :--- | :--- | :--- |
| **ADMIN** | `admin` | `1234` | Acceso total a todos los endpoints (CRUD completo). |
| **STANDARD** | `usuario` | `1234` | Acceso de lectura y valoración de frases. |

## Swagger / OpenAPI

La documentación interactiva de la API está disponible en la siguiente URL una vez iniciada la aplicación:

*   http://localhost:8085/swagger-ui/index.html