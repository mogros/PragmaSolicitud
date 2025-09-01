# Microservicio SOLICITUDES (WebFlux + R2DBC + Hexagonal)

- Puerto por defecto: 8081
- Base de datos: PostgreSQL (configurar en `src/main/resources/application.yml`)
- Para ejecutar en IntelliJ: importar como proyecto Gradle y ejecutar `SolicitudesApplication`.

Endpoints:
- POST /api/v1/solicitud
- PUT /api/v1/solicitud/{id}
- DELETE /api/v1/solicitud/{id}
- GET /api/v1/solicitud
- GET /api/v1/solicitud/{id}
- GET /api/v1/solicitud/buscar?nombre=...

Swagger UI: http://localhost:8081/swagger-ui.html
API Docs: http://localhost:8081/api-docs
