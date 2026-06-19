package ec.edu.espe.andesfin.exceptions;

import java.math.BigDecimal;

public class FondosInsuficientesException extends RuntimeException {
    public final BigDecimal capitalDisponible;
    public final BigDecimal productoMasBarato;

    public FondosInsuficientesException(BigDecimal capitalDisponible, BigDecimal productoMasBarato) {
        super("Fondos insuficientes");
        this.capitalDisponible = capitalDisponible;
        this.productoMasBarato = productoMasBarato;
    }
}