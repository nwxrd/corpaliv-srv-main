package cl.corpaliv.apirest.solicitud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class SolicitudTest {
    @Test
    void nuevaSolicitudInicializaFechaEstadoYMensaje() {
        Solicitud solicitud = new Solicitud("Ana", "ana@example.com", "+569123", "Voluntariado", null);

        assertEquals("Nuevo", solicitud.getEstado());
        assertEquals("", solicitud.getMensaje());
        assertEquals(LocalDate.now(), solicitud.getFecha());
    }

    @Test
    void actualizarRecortaCamposYConvierteMensajeNuloEnVacio() {
        Solicitud solicitud = new Solicitud("Ana", "ana@example.com", "+569123", "Voluntariado", "anterior");

        solicitud.actualizar(new SolicitudRequest(
                " Beatriz ", " beatriz@example.com ", " 987 ", " Donación / Aporte ", null));

        assertEquals("Beatriz", solicitud.getNombre());
        assertEquals("beatriz@example.com", solicitud.getCorreo());
        assertEquals("987", solicitud.getTelefono());
        assertEquals("Donación / Aporte", solicitud.getTipoColaborador());
        assertEquals("", solicitud.getMensaje());
    }

    @Test
    void cambiarEstadoActualizaEstado() {
        Solicitud solicitud = new Solicitud("Ana", "ana@example.com", "+569123", "Voluntariado", "");

        solicitud.cambiarEstado("Concretado");

        assertEquals("Concretado", solicitud.getEstado());
    }
}
