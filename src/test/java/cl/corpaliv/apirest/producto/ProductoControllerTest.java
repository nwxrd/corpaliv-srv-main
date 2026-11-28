package cl.corpaliv.apirest.producto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {
    @Mock
    private ProductoService service;

    private ProductoController controller;

    @BeforeEach
    void setUp() {
        controller = new ProductoController(service);
    }

    @Test
    void listarRetornaProductosDelServicio() {
        List<Producto> productos = List.of(new Producto(1, "Producto", "Descripción", 1000));
        when(service.listar()).thenReturn(productos);

        assertSame(productos, controller.listar());
        verify(service).listar();
    }

    @Test
    void obtenerDelegaElIdentificadorAlServicio() {
        Producto producto = new Producto(7, "Producto", "Descripción", 1000);
        when(service.obtener(7)).thenReturn(producto);

        Producto resultado = controller.obtener(7);

        assertSame(producto, resultado);
        assertEquals(Integer.valueOf(7), resultado.getId());
        verify(service).obtener(7);
    }
}
