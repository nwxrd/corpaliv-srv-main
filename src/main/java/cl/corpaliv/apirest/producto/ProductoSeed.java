package cl.corpaliv.apirest.producto;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductoSeed {
    @Bean
    CommandLineRunner cargarProductos(ProductoRepository repository) {
        return args -> {
            if (repository.count() > 0) return;
            repository.save(new Producto(1, "Pack sal de Cahuil", "Pack 4 sales de cahuil miniatura", 10990));
            repository.save(new Producto(2, "Guatero de semillas", "Ingredientes naturales", 11990));
            repository.save(new Producto(3, "Difusor Colgante", "Aromatizante de 8ml", 7500));
            repository.save(new Producto(4, "Sales de Baño", "Sales relajantes", 17990));
            repository.save(new Producto(5, "Bolsa Alba Lab", "Bolsa ecologica de algodon medidas 40x60cm", 4990));
            repository.save(new Producto(6, "Farol de luz", "Pequeño faro de luz decorativo", 11990));
        };
    }
}