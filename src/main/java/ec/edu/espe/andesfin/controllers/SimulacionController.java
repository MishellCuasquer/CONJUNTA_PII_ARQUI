package ec.edu.espe.andesfin.controllers;

import ec.edu.espe.andesfin.dtos.SimulacionRequestDTO;
import ec.edu.espe.andesfin.dtos.SimulacionResponseDTO;
import ec.edu.espe.andesfin.models.Simulacion;
import ec.edu.espe.andesfin.repositories.SimulacionRepository;
import ec.edu.espe.andesfin.services.SimulacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/simulaciones")
@RequiredArgsConstructor
public class SimulacionController {

    private final SimulacionService simulacionService;
    private final SimulacionRepository simulacionRepository;

    @PostMapping
    public ResponseEntity<SimulacionResponseDTO> crearSimulacion(@RequestBody SimulacionRequestDTO request) throws Exception { // [cite: 90, 129]
        return ResponseEntity.ok(simulacionService.procesarSimulacion(request));
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<Map<String, Object>>> consultarSimulaciones(@PathVariable UUID usuarioId) { // [cite: 92, 360]
        List<Simulacion> simulaciones = simulacionRepository.findByUsuarioId(usuarioId);
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();

        List<Map<String, Object>> response = simulaciones.stream().map(s -> {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", s.getId());
            map.put("usuario_id", s.getUsuarioId());
            map.put("fecha_simulacion", s.getFechaSimulacion().toString() + "Z");
            map.put("capital_disponible", s.getCapitalDisponible());
            map.put("ganancia_total", s.getGananciaTotal());

            // FORMA PROFESIONAL: Parsear el JSON para contar los elementos exactos
            try {
                int cantidadProductos = mapper.readTree(s.getProductosSeleccionados()).size();
                map.put("cantidad_productos", cantidadProductos); //
            } catch (Exception e) {
                map.put("cantidad_productos", 0);
            }

            // Calculamos el retorno porcentaje histórico
            java.math.BigDecimal retorno = s.getGananciaTotal()
                    .multiply(new java.math.BigDecimal("100"))
                    .divide(s.getCapitalDisponible(), 2, java.math.RoundingMode.HALF_UP);
            map.put("retorno_porcentaje", retorno); //

            return map;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}