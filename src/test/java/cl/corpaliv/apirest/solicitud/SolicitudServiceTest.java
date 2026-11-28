package cl.corpaliv.apirest.solicitud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class SolicitudServiceTest {
    @Mock
    private SolicitudRepository repository;

    private SolicitudService service;

    @BeforeEach
    void setUp() {
        service = new SolicitudService(repository);
    }

    @Test
    void crearRecortaCamposPrincipalesAntesDeGuardar() {
        SolicitudRequest request = request(" Ana ", " ana@example.com ", " +569123 ", " Voluntariado ", " mensaje ");
        when(repository.save(any(Solicitud.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Solicitud creada = service.crear(request);

        ArgumentCaptor<Solicitud> captor = ArgumentCaptor.forClass(Solicitud.class);
        verify(repository).save(captor.capture());
        assertEquals("Ana", creada.getNombre());
        assertEquals("ana@example.com", creada.getCorreo());
        assertEquals("+569123", creada.getTelefono());
        assertEquals("Voluntariado", creada.getTipoColaborador());
        assertEquals("Nuevo", creada.getEstado());
        assertEquals(" mensaje ", creada.getMensaje());
        assertSame(creada, captor.getValue());
    }

    @Test
    void listarOrdenaSolicitudesPorIdDescendente() {
        List<Solicitud> solicitudes = List.of(solicitud());
        when(repository.findAll(Sort.by(Sort.Direction.DESC, "id"))).thenReturn(solicitudes);

        assertSame(solicitudes, service.listar());
        verify(repository).findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    @Test
    void obtenerRetornaSolicitudExistente() {
        Solicitud solicitud = solicitud();
        when(repository.findById(4L)).thenReturn(Optional.of(solicitud));

        assertSame(solicitud, service.obtener(4L));
    }

    @Test
    void obtenerSolicitudInexistenteLanzaNotFound() {
        when(repository.findById(404L)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> service.obtener(404L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    @Test
    void actualizarModificaYGuardaSolicitudExistente() {
        Solicitud solicitud = solicitud();
        when(repository.findById(4L)).thenReturn(Optional.of(solicitud));
        when(repository.save(solicitud)).thenReturn(solicitud);

        Solicitud actualizada = service.actualizar(
                4L, request(" Ana Nueva ", " nueva@example.com ", " 123 ", " Voluntariado ", " texto "));

        assertSame(solicitud, actualizada);
        assertEquals("Ana Nueva", solicitud.getNombre());
        assertEquals("nueva@example.com", solicitud.getCorreo());
        assertEquals("123", solicitud.getTelefono());
        assertEquals("texto", solicitud.getMensaje());
        verify(repository).save(solicitud);
    }

    @Test
    void cambiarEstadoGuardaEstadoNuevo() {
        Solicitud solicitud = solicitud();
        when(repository.findById(4L)).thenReturn(Optional.of(solicitud));
        when(repository.save(solicitud)).thenReturn(solicitud);

        Solicitud actualizada = service.cambiarEstado(4L, new EstadoRequest("Contactado"));

        assertSame(solicitud, actualizada);
        assertEquals("Contactado", solicitud.getEstado());
        verify(repository).save(solicitud);
    }

    @Test
    void eliminarSolicitudExistenteLaElimina() {
        when(repository.existsById(4L)).thenReturn(true);

        service.eliminar(4L);

        verify(repository).deleteById(4L);
    }

    @Test
    void eliminarSolicitudInexistenteLanzaNotFoundSinEliminar() {
        when(repository.existsById(404L)).thenReturn(false);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> service.eliminar(404L));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(repository, never()).deleteById(404L);
    }

    private Solicitud solicitud() {
        return new Solicitud("Ana", "ana@example.com", "+569123", "Voluntariado", "mensaje");
    }

    private SolicitudRequest request(String nombre, String correo, String telefono, String tipo, String mensaje) {
        return new SolicitudRequest(nombre, correo, telefono, tipo, mensaje);
    }
}
