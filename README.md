# Corpaliv API

Microservicio Spring Boot autónomo. No forma parte del build Android: la aplicación Kotlin lo consume por HTTP usando Retrofit.

## Ejecutar

Requiere JDK 21 o superior. Desde esta carpeta:

```powershell
./mvnw.cmd spring-boot:run
```

La API queda disponible en `http://localhost:8080`. Usa H2 en modo archivo y crea el catálogo inicial en el primer arranque. La base queda en `data/`.

## Pruebas

Ejecuta las pruebas unitarias del backend con:

```powershell
.\mvnw.cmd test
```

El build de Docker Compose también ejecuta las pruebas antes de empaquetar la API.

Credenciales locales de desarrollo: `admin` / `admin1234`. Cambia ambas antes de desplegar:

```powershell
$env:CORPALIV_ADMIN_USER = "admin"
$env:CORPALIV_ADMIN_PASSWORD = "una-clave-local-segura"
./mvnw.cmd spring-boot:run
```

## Ejecutar con Docker Compose

Requiere Docker Desktop con Compose. Desde esta carpeta:

```powershell
docker compose up --build
```

Compose levanta PostgreSQL y la API; los datos de PostgreSQL persisten en el volumen `postgres_data`. La API queda en `http://localhost:9080` (puerto local `9080`, puerto del contenedor `8080`). Para detener los servicios usa `docker compose down`; para borrar también la base persistida, usa `docker compose down -v`.

Los valores predeterminados son solo para desarrollo. Antes de iniciar, configura contraseñas propias en un archivo `.env` local:

```dotenv
POSTGRES_USER=apirest
POSTGRES_PASSWORD=cambia-esta-clave
CORPALIV_ADMIN_USER=admin
CORPALIV_ADMIN_PASSWORD=cambia-esta-otra-clave
```

Puedes cambiar los puertos publicados con `API_PORT` y `POSTGRES_PORT`.

## Endpoints

| Método | Ruta | Acceso | Función |
| --- | --- | --- | --- |
| `GET` | `/api/v1/productos` | Público | Listar catálogo |
| `GET` | `/api/v1/productos/{id}` | Público | Obtener producto |
| `POST` | `/api/v1/solicitudes` | Público | Crear solicitud de colaboración |
| `GET` | `/api/v1/admin/session` | Administrador | Validar credenciales |
| `GET` | `/api/v1/admin/solicitudes` | Administrador | Listar solicitudes |
| `GET` | `/api/v1/admin/solicitudes/{id}` | Administrador | Obtener solicitud |
| `PUT` | `/api/v1/admin/solicitudes/{id}` | Administrador | Editar datos de solicitud |
| `PATCH` | `/api/v1/admin/solicitudes/{id}/estado` | Administrador | Cambiar estado |
| `DELETE` | `/api/v1/admin/solicitudes/{id}` | Administrador | Eliminar solicitud |

La autenticación administrativa usa HTTP Basic. Las solicitudes nuevas parten en estado `Nuevo`; los estados válidos son `Nuevo`, `Contactado` y `Concretado`.

Ejemplo de `POST /api/v1/solicitudes`:

```json
{
  "nombre": "Ana Pérez",
  "correo": "ana@example.com",
  "telefono": "+569 12345678",
  "tipoColaborador": "Voluntariado",
  "mensaje": "Quiero participar como voluntaria"
}
```

## Android

El emulador Android usa por defecto `http://10.0.2.2:8080/`. Para un teléfono físico, compila la app indicando la IP local del equipo que ejecuta este servicio:

```powershell
./gradlew.bat :app:assembleDebug -PCORPALIV_API_BASE_URL=http://192.168.1.20:8080/
```

La configuración HTTP sin TLS solo está habilitada en el manifest de `debug`. Para publicar, usa HTTPS y define la URL del servicio de producción.

La pantalla Novedades consume aparte `https://jsonplaceholder.typicode.com/posts`; esos posts son datos de demostración y no se guardan en la API de Corpaliv.

