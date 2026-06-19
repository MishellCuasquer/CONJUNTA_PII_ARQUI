package ec.edu.espe.andesfin.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ProductoDTO {
    private UUID id;
    private String nombre;
    private String descripcion;
    private BigDecimal costo;

    @JsonProperty("porcentaje_retorno")
    private BigDecimal porcentajeRetorno;
    private Boolean activo;
}