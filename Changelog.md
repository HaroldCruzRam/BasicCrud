# Changelog

Todos los cambios relevantes de este proyecto se documentan en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/),
y este proyecto sigue [Semantic Versioning](https://semver.org/lang/es/).

---

## [1.0.0] — 2026-04-20

### Added
- API REST `basicCrud` para la gestión de usuarios con operaciones CRUD completas
- Migraciones de base de datos con Flyway (`V1__Create_Table_Usuarios.sql`, `V2__Add_Usuarios.sql`)
- Documentación automática de la API con Swagger / OpenAPI
- Manejo global de excepciones (`GlobalExceptionHandler`) con respuestas de error estandarizadas
- DTOs de entrada (`UsuarioCreateRequest`, `UsuarioUpdateRequest`)
- Contenedorización completa con Docker Compose: servicios `postgresql`, `api-manager`, `mysql` y `backend`
- Multi-stage build en el `Dockerfile` del backend para generar una imagen ligera de producción
- Archivo `.env` en la raíz para configuración de puertos sin modificar el `docker-compose.yml`
- Archivo `backend/backend.env` para variables de entorno internas del backend
- Configuración de WSO2 API Manager con soporte para PostgreSQL
- API exportada (`BasicCrudAPI_1.0.0.zip`) lista para importar con `apictl`

---

## [1.0.0] — 2026-04-20

### Added
- `README.md` con instrucciones de instalación, configuración y uso
- `CHANGELOG.md` para el seguimiento de cambios del proyecto
- `.gitignore` archivos y directorios a ignorar. De momento vacío
