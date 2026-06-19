package ec.edu.espe.andesfin.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoSeleccionadoDTO {
    private String nombre;
    private BigDecimal precio;

    @JsonProperty("porcentaje_ganancia")
    private BigDecimal porcentajeGanancia;

    @JsonProperty("ganancia_esperada")
    private BigDecimal gananciaEsperada;
}