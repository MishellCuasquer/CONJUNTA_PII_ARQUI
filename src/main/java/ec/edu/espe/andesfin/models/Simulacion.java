package ec.edu.espe.andesfin.models;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "simulaciones")
@Data
public class Simulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // UUID, clave primaria [cite: 53]

    @Column(name = "usuario_id", nullable = false)
    private UUID usuarioId; // UUID, clave foránea [cite: 54]

    @Column(name = "fecha_simulacion", nullable = false)
    private LocalDateTime fechaSimulacion; // timestamp [cite: 55]

    @Column(name = "capital_disponible", precision = 10, scale = 2, nullable = false)
    private BigDecimal capitalDisponible; // decimal, 10,2 [cite: 56]

    @Column(name = "ganancia_total", precision = 10, scale = 2, nullable = false)
    private BigDecimal gananciaTotal; // decimal, 10,2 [cite: 57]

    // Usamos JSON porque el requerimiento permite "JSON o relación muchos a muchos"
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "productos_seleccionados", columnDefinition = "jsonb", nullable = false)
    private String productosSeleccionados;
}