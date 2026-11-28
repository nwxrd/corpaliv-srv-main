package cl.corpaliv.apirest.producto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {
    @Mock
    private ProductoRepository repository;

    private ProductoService service;

    @BeforeEach
    void setUp() {
        service = new ProductoService(repository);
    }

    @Test
    void listarRetornaProductosDelRepositorio() {
        List<Producto> productos = List.of(new Producto(1, "Producto", "Descripción", 1000));
        when(repository.findAll()).thenReturn(productos);

        assertSame(productos, service.listar());
        verify(repository).findAll();
    }

    @Test
    void obtenerRetornaProductoExistente() {
        Producto producto = new Producto(1, "Producto", "Descripción", 1000);
        when(repository.findById(1)).thenReturn(Optional.of(producto));

        assertSame(producto, service.obtener(1));
        verify(repository).findById(1);
    }

    @Test
    void obtenerProductoInexistenteLanzaNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> service.obtener(99));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}
