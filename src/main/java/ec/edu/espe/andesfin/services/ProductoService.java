package ec.edu.espe.andesfin.services;

import ec.edu.espe.andesfin.models.ProductoFinanciero;
import ec.edu.espe.andesfin.repositories.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<ProductoFinanciero> obtenerActivos() {
        return productoRepository.findByActivoTrue();
    }
}