package cl.corpaliv.apirest.producto;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductoService {
    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto obtener(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                                new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }
}