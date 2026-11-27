package cl.corpaliv.apirest.solicitud;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record EstadoRequest(
        @NotBlank @Pattern(regexp = "Nuevo|Contactado|Concretado") String estado) {
}