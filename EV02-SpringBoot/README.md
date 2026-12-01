# AA3-EV01 — Morell Corp S.A.S.
Base funcional AA2-EV02; revisión de estándares y documentación.
Continuación de EV01: proveedor, esquema morell_proveedor_demo. No crea ni altera tablas. Antes de ejecutar, comprobar SHOW CREATE TABLE proveedor y permisos SELECT, INSERT, UPDATE, DELETE del usuario local.

## Ubuntu
```bash
sudo apt install openjdk-17-jdk maven curl
mysql -u morell_app -p morell_proveedor_demo -e 'SHOW CREATE TABLE proveedor\G'
export DB_USER=morell_app
read -rsp 'Clave MySQL: ' DB_PASSWORD; echo
export DB_PASSWORD
mvn clean package
java -jar target/proveedor-1.0.0.war
```
En otra terminal ejecutar las pruebas de PRUEBAS.md. No publicar claves ni datos reales. API local sin autenticación, no apta para producción.
Repositorio del proyecto: https://github.com/jhonnyvaloismurillo-oss/morell-clientes-ga7
Para preservar EV01, copiar esta carpeta como subcarpeta EV02-SpringBoot dentro del repositorio existente, revisar git status, git add EV02-SpringBoot, git commit -m "Implementa CRUD REST proveedor EV02", git push. Confirmar rama y enlace final.

## Interfaz Servlet y JSP
Empaquetar con `mvn clean package` y ejecutar `java -jar target/proveedor-1.0.0.war` con DB_USER y DB_PASSWORD definidos. Abrir http://127.0.0.1:8080/proveedores. El formulario utiliza POST y el listado GET. La API REST conserva el CRUD completo.

Para una instalación nueva, ejecutar como administrador Base_de_datos/proveedor.sql y configurar un usuario local con permisos CRUD.
