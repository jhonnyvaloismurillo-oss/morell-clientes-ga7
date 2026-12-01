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

## GA7-220501096-AA3-EV02 - Pruebas y validaciones

Proyecto: Morell Corp S.A.S.
Aprendiz: Jhonny Alejandro Bernal Valois.
Ficha: 3336208.
Fecha de ejecución: 1 de diciembre de 2026.

### Resultados funcionales

| Prueba | Resultado | Estado |
|---|---|---|
| Registro mediante formulario web | Registro exitoso | Aprobada |
| Listado de proveedores | Datos visibles | Aprobada |
| Consulta individual REST | Datos correctos | Aprobada |
| Actualización REST | HTTP 200 | Aprobada |
| Eliminación REST | HTTP 204 | Aprobada |
| Consulta de registro eliminado | HTTP 404 | Aprobada |
| NIT duplicado | Registro rechazado | Aprobada |
| Campos obligatorios | Registro rechazado | Aprobada |
| Espacios en blanco | Registro rechazado | Aprobada |
| Correo inválido | Registro rechazado | Aprobada |
| Teléfono inválido | Registro rechazado | Aprobada |
| Teléfono internacional | Registro aceptado | Aprobada |
| Tildes y caracteres especiales | Datos conservados | Aprobada |
| Límites de longitud | Validaciones correctas | Aprobada |
| Estado activo e inactivo | Correcto | Aprobada |
| Estado nulo | HTTP 400 | Aprobada |
| Persistencia en MySQL | Datos conservados | Aprobada |
| Validación de fechas | No existen campos de fecha | No aplica |

### Defecto DEF-001

Problema detectado: el campo teléfono permitía almacenar letras.

Corrección implementada:
- Validación Pattern en la entidad Proveedor.
- Validación pattern en el formulario JSP.
- Conservación del límite de 20 caracteres.
- Compatibilidad con prefijos internacionales y separadores.
- Conservación del carácter opcional del campo.

Pruebas posteriores:
- Teléfono con letras: rechazado.
- Teléfono alfanumérico: rechazado.
- Teléfono compuesto únicamente por guiones: rechazado.
- Teléfono válido: aceptado.
- Teléfono internacional: aceptado.
- Solicitud REST inválida: HTTP 400.

Estado del defecto: solucionado en los casos probados.

### Verificación final

- Compilación Maven: BUILD SUCCESS.
- Siete pruebas agrupadas REST: aprobadas.
- Once pruebas adicionales de validación: aprobadas.
- Restauración del registro de prueba: correcta.
- Total final de proveedores: 5.
- Coincidencias del proveedor eliminado: 0.
- Teléfonos con letras: 0.

Las pruebas se ejecutaron con datos ficticios en un entorno local
Ubuntu, Java 17, Spring Boot, Maven y MySQL.
