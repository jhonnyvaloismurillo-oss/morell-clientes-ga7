# Pruebas manuales (procedimiento reproducible; resultados reales en el informe)
En otra terminal:
```bash
URL=http://localhost:8080/api/proveedores
curl -i -X POST "$URL" -H 'Content-Type: application/json' -d '{"nit":"EV02-001","razonSocial":"Proveedor prueba","contacto":"Ana Demo","telefono":"3000000000","correo":"demo@example.com","direccion":"Direccion ficticia","estado":true}'
```
Esperado 201. Copiar idProveedor de la respuesta y reemplazar 123 abajo. Si el NIT existe, usar otro NIT de prueba.
```bash
ID=123
curl -i "$URL"
curl -i "$URL/$ID"
mysql -u morell_app -p morell_proveedor_demo -e "SELECT * FROM proveedor WHERE id_proveedor=$ID;"
curl -i -X PUT "$URL/$ID" -H 'Content-Type: application/json' -d '{"nit":"EV02-001","razonSocial":"Proveedor actualizado","contacto":"Ana Demo","telefono":"3000000001","correo":"demo@example.com","direccion":"Direccion ficticia","estado":false}'
curl -i "$URL/$ID"
mysql -u morell_app -p morell_proveedor_demo -e "SELECT * FROM proveedor WHERE id_proveedor=$ID;"
curl -i -X DELETE "$URL/$ID"
curl -i "$URL/$ID"
mysql -u morell_app -p morell_proveedor_demo -e "SELECT * FROM proveedor WHERE id_proveedor=$ID;"
```
Esperados: GET 200, PUT 200 con cambios, DELETE 204, GET posterior 404 y consulta SQL sin filas. Eliminar solo el registro de prueba. Capturar cada operación y su verificación SQL. Si se cambió el NIT, usar el mismo en PUT.
Prueba negativa: POST con nit vacío y razonSocial vacía debe devolver 400; repetir POST con NIT existente debe devolver 409. No usar datos reales.

Pruebas negativas: ejecutar antes de DELETE. Prueba web: abrir /proveedores, registrar un NIT ficticio nuevo y verificar el listado y MySQL.
