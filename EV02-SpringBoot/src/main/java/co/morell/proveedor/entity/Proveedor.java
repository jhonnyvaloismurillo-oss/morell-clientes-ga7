package co.morell.proveedor.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;
// Mapeo explícito de la tabla existente en EV01.
@Entity @Table(name="proveedor")
public class Proveedor {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id_proveedor") @JsonProperty(access=JsonProperty.Access.READ_ONLY)
    private Long idProveedor;
    public Long getIdProveedor() { return idProveedor; }
    @NotBlank @Size(max=20) @Column(name="nit", length=20, nullable=false, unique=true)
    private String nit;
    @NotBlank @Size(max=120) @Column(name="razon_social", length=120, nullable=false)
    private String razonSocial;
    @Size(max=100) @Column(name="contacto", length=100)
    private String contacto;
    @Size(max=20) @Column(name="telefono", length=20)
    private String telefono;
    @Size(max=120) @Email @Column(name="correo", length=120)
    private String correo;
    @Size(max=180) @Column(name="direccion", length=180)
    private String direccion;
    @NotNull @Column(name="estado", nullable=false)
    private Boolean estado = true;
    public String getNit() { return nit; }
    public void setNit(String value) { this.nit = value; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String value) { this.razonSocial = value; }
    public String getContacto() { return contacto; }
    public void setContacto(String value) { this.contacto = value; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String value) { this.telefono = value; }
    public String getCorreo() { return correo; }
    public void setCorreo(String value) { this.correo = value; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String value) { this.direccion = value; }
    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean value) { this.estado = value; }
}
