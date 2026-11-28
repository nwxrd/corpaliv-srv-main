package cl.corpaliv.apirest.solicitud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.net.URI;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class SolicitudControllerTest {
    @Mock
    private SolicitudService service;

    private SolicitudController controller;

    @BeforeEach
    void setUp() {
        controller = new SolicitudController(service);
    }

    @Test
    void crearRetornaCreatedConUbicacionYEntidad() {
        Solicitud solicitud = mock(Solicitud.class);
        when(solicitud.getId()).thenReturn(17L);
        when(service.crear(request())).thenReturn(solicitud);

        ResponseEntity<Solicitud> response = controller.crear(request());

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(URI.create("/api/v1/admin/solicitudes/17"), response.getHeaders().getLocation());
        assertSame(solicitud, response.getBody());
        verify(service).crear(request());
    }

    @Test
    void validarSesionRetornaNoContent() {
        assertEquals(HttpStatus.NO_CONTENT, controller.validarSesion().getStatusCode());
    }

    @Test
    void listarDelegaAlServicio() {
        List<Solicitud> solicitudes = List.of(solicitud());
        when(service.listar()).thenReturn(solicitudes);

        assertSame(solicitudes, controller.listar());
        verify(service).listar();
    }

    @Test
    void obtenerDelegaIdentificadorAlServicio() {
        Solicitud solicitud = solicitud();
        when(service.obtener(4L)).thenReturn(solicitud);

        assertSame(solicitud, controller.obtener(4L));
        verify(service).obtener(4L);
    }

    @Test
    void actualizarDelegaSolicitudYRequestAlServicio() {
        Solicitud solicitud = solicitud();
        SolicitudRequest request = request();
        when(service.actualizar(4L, request)).thenReturn(solicitud);

        assertSame(solicitud, controller.actualizar(4L, request));
        verify(service).actualizar(4L, request);
    }

    @Test
    void cambiarEstadoDelegaRequestAlServicio() {
        Solicitud solicitud = solicitud();
        EstadoRequest request = new EstadoRequest("Contactado");
        when(service.cambiarEstado(4L, request)).thenReturn(solicitud);

        assertSame(solicitud, controller.cambiarEstado(4L, request));
        verify(service).cambiarEstado(4L, request);
    }

    @Test
    void eliminarRetornaNoContentLuegoDeDelegar() {
        ResponseEntity<Void> response = controller.eliminar(4L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(service).eliminar(4L);
    }

    private Solicitud solicitud() {
        return new Solicitud("Ana", "ana@example.com", "+569123", "Voluntariado", "mensaje");
    }

    private SolicitudRequest request() {
        return new SolicitudRequest("Ana", "ana@example.com", "+569123", "Voluntariado", "mensaje");
    }
}
