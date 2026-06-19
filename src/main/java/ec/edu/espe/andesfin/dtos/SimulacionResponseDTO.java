package ec.edu.espe.andesfin.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL) // Para no mostrar campos nulos en el JSON
public class SimulacionResponseDTO {
    private UUID id;

    @JsonProperty("usuario_id")
    private UUID usuarioId;

    @JsonProperty("fecha_simulacion")
    private String fechaSimulacion;

    @JsonProperty("capital_disponible")
    private BigDecimal capitalDisponible;

    @JsonProperty("productos_seleccionados")
    private List<ProductoSeleccionadoDTO> productosSeleccionados;

    @JsonProperty("costo_total")
    private BigDecimal costoTotal;

    @JsonProperty("capital_restante")
    private BigDecimal capitalRestante;

    @JsonProperty("ganancia_total")
    private BigDecimal gananciaTotal;

    @JsonProperty("retorno_total_porcentaje")
    private BigDecimal retornoTotalPorcentaje;

    @JsonProperty("eficiencia_capital")
    private BigDecimal eficienciaCapital;

    private String mensaje;
}