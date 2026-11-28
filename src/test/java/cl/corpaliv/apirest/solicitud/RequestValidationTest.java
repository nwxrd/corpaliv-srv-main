package cl.corpaliv.apirest.solicitud;

import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class RequestValidationTest {
    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        validatorFactory.close();
    }

    @Test
    void solicitudValidaNoTieneErrores() {
        SolicitudRequest request = new SolicitudRequest(
                "Ana", "ana@example.com", "+56912345678", "Voluntariado", "Quiero colaborar");

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void solicitudRechazaCorreoTipoYCamposObligatoriosInvalidos() {
        SolicitudRequest request = new SolicitudRequest("", "correo-invalido", "", "Otro tipo", null);

        assertTrue(validator.validate(request).size() >= 4);
    }

    @Test
    void estadoSoloAceptaValoresPermitidos() {
        assertTrue(validator.validate(new EstadoRequest("Contactado")).isEmpty());
        assertTrue(!validator.validate(new EstadoRequest("Pendiente")).isEmpty());
    }
}
