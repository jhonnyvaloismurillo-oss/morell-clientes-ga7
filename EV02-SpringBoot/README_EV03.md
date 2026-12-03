# Morell Corp S.A.S. - API REST de proveedores

Evidencia: GA7-220501096-AA5-EV03

## Tecnologias

Java 17, Maven, Spring Boot 3.5.8, JPA,
Jakarta Bean Validation, MySQL y GitHub.

## Base de datos

Esquema: morell_proveedor_demo
Tabla: proveedor
Permisos requeridos: SELECT, INSERT, UPDATE, DELETE.

## Ejecucion desde la raiz del repositorio

    export SPRING_DATASOURCE_USERNAME=morell_api
    read -rsp "Clave MySQL: " SPRING_DATASOURCE_PASSWORD
    export SPRING_DATASOURCE_PASSWORD
    echo
    mvn -f EV02-SpringBoot/pom.xml clean package
    java -jar EV02-SpringBoot/target/proveedor-1.0.0.war --server.address=127.0.0.1

## Servicios REST

- POST /api/proveedores
- GET /api/proveedores
- GET /api/proveedores/{id}
- PUT /api/proveedores/{id}
- DELETE /api/proveedores/{id}

## Mejoras EV03

- Validacion explicita de NIT duplicado.
- Manejo global de excepciones.
- Respuestas JSON estructuradas.
- Manejo HTTP 400, 404 y 409.
- Conservacion del modelo de datos.
- Comprobaciones funcionales aprobadas: 15/15.

## Seguridad

No publicar contrasenas ni archivos .env.
API de demostracion local sin autenticacion.
No apta para produccion sin controles adicionales.
