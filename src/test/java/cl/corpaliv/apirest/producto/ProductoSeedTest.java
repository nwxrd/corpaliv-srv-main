package cl.corpaliv.apirest.producto;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductoSeedTest {
    @Mock
    private ProductoRepository repository;

    @Test
    void cargaCatalogoInicialCuandoNoHayProductos() throws Exception {
        when(repository.count()).thenReturn(0L);
        ProductoSeed seed = new ProductoSeed();

        seed.cargarProductos(repository).run();

        verify(repository, times(6)).save(org.mockito.ArgumentMatchers.any(Producto.class));
    }

    @Test
    void noDuplicaCatalogoCuandoYaHayProductos() throws Exception {
        when(repository.count()).thenReturn(1L);
        ProductoSeed seed = new ProductoSeed();

        seed.cargarProductos(repository).run();

        verify(repository, never()).save(org.mockito.ArgumentMatchers.any(Producto.class));
    }
}
