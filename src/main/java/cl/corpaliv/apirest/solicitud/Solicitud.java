package cl.corpaliv.apirest.solicitud;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "solicitudes")
public class Solicitud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 160)
    private String correo;

    @Column(nullable = false, length = 30)
    private String telefono;

    @Column(nullable = false, length = 80)
    private String tipoColaborador;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false, length = 30)
    private String estado;

    @Column(length = 1000)
    private String mensaje;

    protected Solicitud() {
    }

    public Solicitud(String nombre, String correo, String telefono, String tipoColaborador, String mensaje) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.tipoColaborador = tipoColaborador;
        this.fecha = LocalDate.now();
        this.estado = "Nuevo";
        this.mensaje = mensaje == null ? "" : mensaje;
    }

    public void actualizar(SolicitudRequest request) {
        nombre = request.nombre().trim();
        correo = request.correo().trim();
        telefono = request.telefono().trim();
        tipoColaborador = request.tipoColaborador().trim();
        mensaje = request.mensaje() == null ? "" : request.mensaje().trim();
    }

    public void cambiarEstado(String estado) { this.estado = estado; }
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public String getTipoColaborador() { return tipoColaborador; }
    public LocalDate getFecha() { return fecha; }
    public String getEstado() { return estado; }
    public String getMensaje() { return mensaje; }
}