package ec.edu.espe.andesfin.models;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "usuarios")
@Data // Esto es de Lombok, nos crea los Getters y Setters automáticamente
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; // UUID, clave primaria [cite: 40]

    @Column(nullable = false)
    private String nombre; // string [cite: 41]

    @Column(nullable = false, unique = true)
    private String email; // string, único [cite: 42]

    // decimal, 10,2 significa máximo 10 dígitos en total, con 2 decimales
    @Column(name = "capital_disponible", precision = 10, scale = 2, nullable = false)
    private BigDecimal capitalDisponible; // decimal, 10,2 [cite: 43]
}