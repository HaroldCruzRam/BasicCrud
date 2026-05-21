# Examen Interno Chakray

Repositorio del examen interno solicitado como parte del curso de capacitación de Chakray.

El examen consiste en publicar en **WSO2 API Manager** una API llamada `basicCrud`, donde el usuario `test.apim` tenga los permisos necesarios para suscribirse y probarla.

---

## Descripción general

La API expone operaciones CRUD para la gestión de usuarios. Fue desarrollada con **Java 17 + Spring Boot**, usando las siguientes dependencias adicionales:

- **Flyway** — migración y control de versiones de la base de datos
- **Lombok** — reducción de código repetitivo mediante anotaciones
- **Swagger / OpenAPI** — generación automática de documentación

---

## Prerequisitos

Antes de iniciar, asegúrate de tener instaladas las siguientes herramientas:

- **Docker Compose** — [documentación oficial de instalación](https://docs.docker.com/compose/install/)
- **apictl** — [documentación oficial de WSO2 apictl](https://apim.docs.wso2.com/en/latest/install-and-setup/setup/api-controller/getting-started-with-wso2-api-controller/)

---

## Estructura del proyecto

```
.
├── .env                            # Variables de entorno (puertos). Editar en caso de conflictos
├── backend/
│   ├── backend.env                 # Variables de entorno del backend
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/chakray/basiccrud/
│       │   │   ├── BasicCrudApplication.java
│       │   │   ├── controller/
│       │   │   │   └── UsuarioController.java
│       │   │   ├── dto/
│       │   │   │   ├── request/
│       │   │   │   │   ├── UsuarioCreateRequest.java
│       │   │   │   │   └── UsuarioUpdateRequest.java
│       │   │   │   └── response/
│       │   │   │       ├── ErrorResponse.java
│       │   │   │       └── UsuarioResponse.java
│       │   │   ├── exception/
│       │   │   │   ├── BusinessException.java
│       │   │   │   ├── GlobalExceptionHandler.java
│       │   │   │   ├── ResourceNotFoundException.java
│       │   │   │   └── ValidationException.java
│       │   │   ├── model/
│       │   │   │   └── Usuario.java
│       │   │   ├── repository/
│       │   │   │   └── UsuarioRepository.java
│       │   │   └── service/
│       │   │       ├── UsuarioService.java
│       │   │       └── impl/
│       │   │           └── UsuarioServiceImpl.java
│       │   └── resources/
│       │       ├── application.properties
│       │       ├── banner.txt
│       │       └── db/migration/
│       │           ├── V1__Create_Table_Usuarios.sql
│       │           └── V2__Add_Usuarios.sql
│       └── test/
│           └── java/com/chakray/basicCrud/
│               └── BasicCrudApplicationTests.java
├── BasicCrudAPI_1.0.0.zip          # API exportada con apictl
├── conf/
│   ├── apim/repository/conf/
│   │   └── deployment.toml
│   └── postgresql/scripts/
│       ├── 01-postgresql_apim.sql
│       └── 02-postgresql_shared.sql
├── docker-compose.yml              # Definición de todos los servicios
└── dockerfiles/
    ├── apim/
    │   └── Dockerfile
    └── backend/
        └── Dockerfile
```

### Archivos clave

| Archivo | Descripción |
|---|---|
| `.env` | Puertos de cada servicio. Editar aquí si hay conflictos con puertos del sistema |
| `backend/backend.env` | Variables de entorno internas del backend (base de datos, puerto) |
| `docker-compose.yml` | Configuración de los servicios: `postgresql`, `api-manager`, `mysql` y `backend` |
| `dockerfiles/` | Dockerfiles para construir las imágenes de `apim` y `backend` |
| `BasicCrudAPI_1.0.0.zip` | API exportada lista para importar con `apictl` |

---

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://gitlab.chakray.org/harold.cruz/basiccrudapi.git
cd basiccrudapi
```

### 2. (Opcional) Ajustar puertos

Si algún puerto entra en conflicto con un servicio local, edita el archivo `.env` en la raíz del proyecto:

```env
POSTGRES_PORT=5433
MYSQL_PORT=3306
WSO2_HTTPS_PORT=9443
WSO2_HTTP_PORT=8280
WSO2_PASSTHROUGH_PORT=8243
BACKEND_PORT=8080
```

### 3. Levantar los servicios

```bash
docker compose up --build
```

---

## Configuración en WSO2

### Crear usuarios

1. Accede al Admin Console en `https://localhost:<WSO2_HTTPS_PORT>/carbon`
2. Inicia sesión con el usuario `admin` y contraseña `admin`
3. Crea los siguientes usuarios con el rol `Internal/publisher`:
   - `test.apim`
   - `subscriber`
   - `consumer`

### Importar la API con apictl

Desde el directorio donde tienes descargado y descomprimido `apictl`, ejecuta los siguientes pasos:

**1. Registrar el ambiente:**
```bash
./apictl add env qa --apim https://localhost:<WSO2_HTTPS_PORT>
```

**2. Iniciar sesión:**
```bash
./apictl login qa -u admin -p admin -k
```

**3. Importar la API:**
```bash
./apictl import api -f <ruta-al-archivo.zip> -e qa -k --import-apis --rotate-revision
```

### Verificar la importación

Accede al Publisher Portal en `https://localhost:<WSO2_HTTPS_PORT>/publisher`. La API `basicCrud` debe aparecer listada.
