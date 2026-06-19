package ec.edu.espe.andesfin.models;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "productos")
@Data
public class ProductoFinanciero {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // UUID, clave primaria [cite: 45]

    @Column(nullable = false)
    private String nombre; // string [cite: 46]

    @Column(columnDefinition = "TEXT")
    private String descripcion; // texto [cite: 48]

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal costo; // decimal, 10,2 [cite: 49]

    @Column(name = "porcentaje_retorno", precision = 5, scale = 2, nullable = false)
    private BigDecimal porcentajeRetorno; // decimal, 5,2 [cite: 50]

    @Column(nullable = false)
    private Boolean activo = true; // booleano [cite: 51]
}