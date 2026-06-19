package ec.edu.espe.andesfin.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ec.edu.espe.andesfin.dtos.*;
import ec.edu.espe.andesfin.exceptions.FondosInsuficientesException;
import ec.edu.espe.andesfin.models.Simulacion;
import ec.edu.espe.andesfin.models.Usuario;
import ec.edu.espe.andesfin.repositories.SimulacionRepository;
import ec.edu.espe.andesfin.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SimulacionService {

    private final SimulacionRepository simulacionRepository;
    private final UsuarioRepository usuarioRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SimulacionResponseDTO procesarSimulacion(SimulacionRequestDTO request) throws JsonProcessingException {
        // 1. VALIDACIONES
        if (request.getUsuarioId() == null) {
            throw new IllegalArgumentException("El ID del usuario es obligatorio.");
        }
        if (request.getCapitalDisponible() == null || request.getCapitalDisponible().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El capital disponible no puede estar vacío y debe ser mayor a cero.");
        }
        if (request.getProductos() == null || request.getProductos().isEmpty()) {
            throw new IllegalArgumentException("Debe enviar al menos un producto candidato para realizar la simulación.");
        }
        for (ProductoRequestDTO p : request.getProductos()) {
            if (p.getPrecio() == null || p.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("El precio del producto '" + p.getNombre() + "' no puede ser nulo o negativo.");
            }
        }

        // 2. VALIDAR EXISTENCIA
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        BigDecimal capital = request.getCapitalDisponible();
        List<ProductoRequestDTO> productos = request.getProductos();

        // 3. FONDOS INSUFICIENTES
        BigDecimal masBarato = productos.stream()
                .map(ProductoRequestDTO::getPrecio)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        if (capital.compareTo(masBarato) < 0) {
            throw new FondosInsuficientesException(capital, masBarato);
        }

        // 4. CALCULAR
        CombinacionOptima optima = calcularMejorCombinacion(productos, capital);
        BigDecimal costoTotal = optima.costoTotal;
        BigDecimal gananciaTotal = optima.gananciaTotal;
        BigDecimal capitalRestante = capital.subtract(costoTotal);
        BigDecimal retornoPorcentaje = costoTotal.compareTo(BigDecimal.ZERO) == 0 ?
                BigDecimal.ZERO : gananciaTotal.divide(costoTotal, 4, RoundingMode.HALF_UP).multiply(new BigDecimal("100"));
        BigDecimal eficienciaCapital = costoTotal.divide(capital, 4, RoundingMode.HALF_UP).multiply(new BigDecimal("100"));

        // 5. GUARDAR
        Simulacion simulacion = new Simulacion();
        simulacion.setUsuarioId(usuario.getId());
        simulacion.setFechaSimulacion(LocalDateTime.now());
        simulacion.setCapitalDisponible(capital);
        simulacion.setGananciaTotal(gananciaTotal);
        simulacion.setProductosSeleccionados(objectMapper.writeValueAsString(optima.seleccionados));
        simulacionRepository.save(simulacion);

        // 6. RESPUESTA
        SimulacionResponseDTO response = new SimulacionResponseDTO();
        response.setId(simulacion.getId());
        response.setUsuarioId(usuario.getId());
        response.setFechaSimulacion(simulacion.getFechaSimulacion().toString() + "Z");
        response.setCapitalDisponible(capital);
        response.setProductosSeleccionados(optima.seleccionados);
        response.setCostoTotal(costoTotal);
        response.setCapitalRestante(capitalRestante);
        response.setGananciaTotal(gananciaTotal);
        response.setRetornoTotalPorcentaje(retornoPorcentaje);
        response.setMensaje("Simulación exitosa con ganancias óptimas");

        return response;
    }

    private CombinacionOptima calcularMejorCombinacion(List<ProductoRequestDTO> productos, BigDecimal capitalMax) {
        CombinacionOptima mejor = new CombinacionOptima();
        buscar(productos, capitalMax, 0, new ArrayList<>(), BigDecimal.ZERO, BigDecimal.ZERO, mejor);
        return mejor;
    }

    private void buscar(List<ProductoRequestDTO> productos, BigDecimal max, int idx, List<ProductoSeleccionadoDTO> actual, BigDecimal costoActual, BigDecimal gananciaActual, CombinacionOptima mejor) {
        if (gananciaActual.compareTo(mejor.gananciaTotal) > 0) {
            mejor.gananciaTotal = gananciaActual;
            mejor.costoTotal = costoActual;
            mejor.seleccionados = new ArrayList<>(actual);
        }
        for (int i = idx; i < productos.size(); i++) {
            ProductoRequestDTO p = productos.get(i);
            if (costoActual.add(p.getPrecio()).compareTo(max) <= 0) {
                BigDecimal ganancia = p.getPrecio().multiply(p.getPorcentajeGanancia()).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
                ProductoSeleccionadoDTO dto = new ProductoSeleccionadoDTO();
                dto.setNombre(p.getNombre());
                dto.setPrecio(p.getPrecio());
                dto.setPorcentajeGanancia(p.getPorcentajeGanancia());
                dto.setGananciaEsperada(ganancia);
                actual.add(dto);
                buscar(productos, max, i + 1, actual, costoActual.add(p.getPrecio()), gananciaActual.add(ganancia), mejor);
                actual.remove(actual.size() - 1);
            }
        }
    }

    private static class CombinacionOptima {
        List<ProductoSeleccionadoDTO> seleccionados = new ArrayList<>();
        BigDecimal costoTotal = BigDecimal.ZERO;
        BigDecimal gananciaTotal = BigDecimal.ZERO;
    }
}