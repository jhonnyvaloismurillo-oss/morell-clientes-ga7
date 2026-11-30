# Morell Corp S.A.S. — módulo de proveedores
GA7-220501096-AA2-EV01. Tabla proveedor basada en GA6-AA2-EV02.
El módulo de clientes se conserva como antecedente de demostración. El módulo de proveedores opera sobre una sola tabla en un esquema de prueba independiente.

Desde la raíz del proyecto, con Java 17, Maven y MySQL instalados:

```bash
sudo mysql < sql/proveedor.sql
```

Un administrador debe crear el usuario local morell_app si no existe, asignarle una contraseña propia y concederle SELECT, INSERT, UPDATE y DELETE sobre morell_proveedor_demo.proveedor. No publique credenciales.

```bash
export DB_URL='jdbc:mysql://localhost:3306/morell_proveedor_demo'
export DB_USER=morell_app
read -rsp 'Contraseña MySQL: ' DB_PASSWORD; echo
export DB_PASSWORD
mvn compile exec:exec -Dexec.executable=java '-Dexec.args=-cp %classpath com.sena.vista.ProveedorMain'
```

Opciones: insertar, listar, actualizar, eliminar y salir. Utilice datos ficticios y el ID generado por MySQL. La eliminación física se prueba exclusivamente con registros sin dependencias; en el sistema integrado se deben respetar las relaciones y reglas de conservación de datos.
