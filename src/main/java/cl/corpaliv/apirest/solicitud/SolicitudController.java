package cl.corpaliv.apirest.solicitud;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class SolicitudController {
    private final SolicitudService service;

    public SolicitudController(SolicitudService service) {
        this.service = service;
    }

    @PostMapping("/solicitudes")
    public ResponseEntity<Solicitud> crear(@Valid @RequestBody SolicitudRequest request) {
        Solicitud creada = service.crear(request);
        return ResponseEntity.created(URI.create("/api/v1/admin/solicitudes/" + creada.getId())).body(creada);
    }

    @GetMapping("/admin/session")
    public ResponseEntity<Void> validarSesion() {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/admin/solicitudes")
    public List<Solicitud> listar() {
        return service.listar();
    }

    @GetMapping("/admin/solicitudes/{id}")
    public Solicitud obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PutMapping("/admin/solicitudes/{id}")
    public Solicitud actualizar(@PathVariable Long id, @Valid @RequestBody SolicitudRequest request) {
        return service.actualizar(id, request);
    }

    @PatchMapping("/admin/solicitudes/{id}/estado")
    public Solicitud cambiarEstado(@PathVariable Long id, @Valid @RequestBody EstadoRequest request) {
        return service.cambiarEstado(id, request);
    }

    @DeleteMapping("/admin/solicitudes/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}