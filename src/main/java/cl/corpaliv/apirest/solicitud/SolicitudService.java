package cl.corpaliv.apirest.solicitud;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class SolicitudService {
    private final SolicitudRepository repository;

    public SolicitudService(SolicitudRepository repository) {
        this.repository = repository;
    }

    public Solicitud crear(SolicitudRequest request) {
        return repository.save(new Solicitud(request.nombre().trim(), request.correo().trim(),
                request.telefono().trim(), request.tipoColaborador().trim(), request.mensaje()));
    }

    @Transactional(readOnly = true)
    public List<Solicitud> listar() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    @Transactional(readOnly = true)
    public Solicitud obtener(Long id) {
        return repository.findById(id).orElseThrow(() -> noEncontrada(id));
    }

    public Solicitud actualizar(Long id, SolicitudRequest request) {
        Solicitud solicitud = obtener(id);
        solicitud.actualizar(request);
        return repository.save(solicitud);
    }

    public Solicitud cambiarEstado(Long id, EstadoRequest request) {
        Solicitud solicitud = obtener(id);
        solicitud.cambiarEstado(request.estado());
        return repository.save(solicitud);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) throw noEncontrada(id);
        repository.deleteById(id);
    }

    private ResponseStatusException noEncontrada(Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitud " + id + " no encontrada");
    }
}