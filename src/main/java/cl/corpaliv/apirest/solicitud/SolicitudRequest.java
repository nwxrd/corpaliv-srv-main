package cl.corpaliv.apirest.solicitud;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public record SolicitudRequest(
        @NotBlank @Size(max = 120) String nombre,
        @NotBlank @Email @Size(max = 160) String correo,
        @NotBlank @Size(max = 30) String telefono,
                @NotBlank @Size(max = 80) @Pattern(regexp = "Donación / Aporte|Alianza RSE Empresa|Voluntariado|Compra Alba Lab") String tipoColaborador,
        @Size(max = 1000) String mensaje) {
}