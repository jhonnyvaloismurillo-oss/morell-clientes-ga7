package co.morell.proveedor.repository;

import co.morell.proveedor.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
/** JPA proporciona las operaciones CRUD sin SQL manual. */
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
}
