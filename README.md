# Morell Corp S.A.S. — CRUD clientes
Java 17, Maven, JDBC y MySQL. Evidencia GA7-220501096-AA2-EV01.
Esquema de demostración aislado, pendiente de contrastar con GA6.

## Ubuntu
```bash
sudo apt update
sudo apt install -y openjdk-17-jdk maven mysql-server git gh unzip zip tree
sudo systemctl start mysql
sudo mysql < sql/clientes.sql
sudo mysql
```
En MySQL (reemplace la contraseña de ejemplo por una propia):
```sql
CREATE USER IF NOT EXISTS 'morell_app'@'localhost' IDENTIFIED BY 'CAMBIE_ESTA_CLAVE';
GRANT SELECT, INSERT, UPDATE, DELETE ON morell_crud_demo.clientes TO 'morell_app'@'localhost';
EXIT;
```
Si el usuario ya existía, use su contraseña actual. En Bash:
```bash
export DB_URL='jdbc:mysql://localhost:3306/morell_crud_demo'
export DB_USER=morell_app
read -rsp 'Contraseña MySQL: ' DB_PASSWORD; echo
export DB_PASSWORD
mvn clean compile
mvn compile exec:exec -Dexec.executable=java '-Dexec.args=-cp %classpath com.sena.vista.Main'
```
## Prueba manual
1. Insertar: Cliente Prueba, prueba@example.com, 3001234567. Anotar ID generado.
2. Listar y comprobar datos.
3. Actualizar ese ID: Cliente Actualizado, actualizado@example.com, 3007654321.
4. Listar nuevamente. En otra terminal: `mysql -u morell_app -p -D morell_crud_demo -e 'SELECT * FROM clientes;'`.
5. Eliminar el ID con confirmación s; listar y repetir SELECT para verificar ausencia.
6. Probar ID inexistente, correo inválido y opción inválida. Salir con 0.
7. Capturar resultados reales, sin contraseñas ni datos personales.

## GitHub
Desde esta carpeta:
```bash
git init -b main
git config user.name 'Jhonny Alejandro Bernal Valois'
read -rp 'Correo de Git: ' GIT_EMAIL
git config user.email "$GIT_EMAIL"
git add .
git diff --cached --stat
git commit -m 'Implementar CRUD de clientes con Java y JDBC'
gh auth login --hostname github.com --git-protocol https --web
gh auth setup-git
gh repo create morell-clientes-ga7 --private --source=. --remote=origin --push
gh repo view --json url --jq .url
```
El repositorio privado requiere acceso para el evaluador. Invítelo o cambie visibilidad si la guía lo exige, sin publicar datos reales. Copie la URL en el documento y enlace.txt.
