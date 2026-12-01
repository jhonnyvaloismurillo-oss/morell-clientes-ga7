package co.morell.proveedor.service;
import co.morell.proveedor.entity.Proveedor;
import co.morell.proveedor.repository.ProveedorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
@Transactional
public class ProveedorService {
    private final ProveedorRepository repository;
    public ProveedorService(ProveedorRepository repository) { this.repository = repository; }
    public Proveedor crear(Proveedor p) { return repository.saveAndFlush(p); }
    @Transactional(readOnly=true)
    public List<Proveedor> listar() { return repository.findAll(); }
    @Transactional(readOnly=true)
    public Proveedor consultar(Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Proveedor no encontrado")); }
    // Actualiza el registro existente sin cambiar su identificador.
    public Proveedor actualizar(Long id, Proveedor datos) {
        Proveedor p = consultar(id);
        p.setNit(datos.getNit());
        p.setRazonSocial(datos.getRazonSocial());
        p.setContacto(datos.getContacto());
        p.setTelefono(datos.getTelefono());
        p.setCorreo(datos.getCorreo());
        p.setDireccion(datos.getDireccion());
        p.setEstado(datos.getEstado());
        return repository.saveAndFlush(p);
    }
    public void eliminar(Long id) { repository.delete(consultar(id)); repository.flush(); }
}
