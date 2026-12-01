# EV02 — Morell Corp S.A.S.
Continuación de EV01: proveedor, esquema morell_proveedor_demo. No crea ni altera tablas. Antes de ejecutar, comprobar SHOW CREATE TABLE proveedor y permisos SELECT, INSERT, UPDATE, DELETE del usuario local.

## Ubuntu
```bash
sudo apt install openjdk-17-jdk maven curl
mysql -u morell_app -p morell_proveedor_demo -e 'SHOW CREATE TABLE proveedor\G'
export DB_USER=morell_app
read -rsp 'Clave MySQL: ' DB_PASSWORD; echo
export DB_PASSWORD
mvn clean package
mvn spring-boot:run
```
En otra terminal ejecutar las pruebas de PRUEBAS.md. No publicar claves ni datos reales. API local sin autenticación, no apta para producción.
Repositorio EV01: https://github.com/jhonnyvaloismurillo-oss/morell-clientes-ga7
Para preservar EV01, copiar esta carpeta como subcarpeta ev02-spring dentro del repositorio existente, revisar git status, git add ev02-spring, git commit -m "Implementa CRUD REST proveedor EV02", git push. Confirmar rama y enlace final.
