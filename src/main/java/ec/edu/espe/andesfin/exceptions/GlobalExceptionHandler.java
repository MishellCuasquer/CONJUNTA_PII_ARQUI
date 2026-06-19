package ec.edu.espe.andesfin.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    // NUEVO: Manejador para las validaciones del Inge Cudco
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleValidations(IllegalArgumentException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Validación de datos");
        body.put("detalle", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FondosInsuficientesException.class)
    public ResponseEntity<Object> handleFondosInsuficientes(FondosInsuficientesException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", "Fondos insuficientes");
        body.put("detalle", "El capital disponible ($" + ex.capitalDisponible + ") es insuficiente para adquirir cualquier producto de la lista.");
        body.put("capital_disponible", ex.capitalDisponible);
        body.put("producto_mas_barato", ex.productoMasBarato);
        body.put("diferencia_necesaria", ex.productoMasBarato.subtract(ex.capitalDisponible));
        body.put("recomendacion", "Aumente su capital o consulte productos con menor inversión mínima.");
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleGeneralException(RuntimeException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}