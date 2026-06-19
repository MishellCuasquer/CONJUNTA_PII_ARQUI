package ec.edu.espe.andesfin.repositories;

import ec.edu.espe.andesfin.models.Simulacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SimulacionRepository extends JpaRepository<Simulacion, UUID> {
    // Esta es la línea mágica que le dice a Spring cómo buscar en la base de datos
    List<Simulacion> findByUsuarioId(UUID usuarioId);
}