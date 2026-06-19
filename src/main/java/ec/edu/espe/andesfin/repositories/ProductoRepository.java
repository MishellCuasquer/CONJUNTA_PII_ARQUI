package ec.edu.espe.andesfin.repositories;

import ec.edu.espe.andesfin.models.ProductoFinanciero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductoRepository extends JpaRepository<ProductoFinanciero, UUID> {
    // Spring Boot crea la consulta automáticamente por el nombre del método
    List<ProductoFinanciero> findByActivoTrue();
}