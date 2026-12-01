package co.morell.proveedor.controller;
import co.morell.proveedor.entity.Proveedor;
import co.morell.proveedor.service.ProveedorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
import java.util.Map;
// API REST local: valida entradas y devuelve estados HTTP.
@RestController @RequestMapping("/api/proveedores")
public class ProveedorController {
    private final ProveedorService service;
    public ProveedorController(ProveedorService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Proveedor crear(@Valid @RequestBody Proveedor p) { return service.crear(p); }
    @GetMapping public List<Proveedor> listar() { return service.listar(); }
    @GetMapping("/{id}") public Proveedor consultar(@PathVariable Long id) { return service.consultar(id); }
    @PutMapping("/{id}") public Proveedor actualizar(@PathVariable Long id, @Valid @RequestBody Proveedor p) { return service.actualizar(id,p); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,String>> conflicto() { return ResponseEntity.status(409).body(Map.of("error","Conflicto de integridad de datos")); }
}
