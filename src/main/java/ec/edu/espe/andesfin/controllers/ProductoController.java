package ec.edu.espe.andesfin.controllers;

import ec.edu.espe.andesfin.dtos.ProductoDTO;
import ec.edu.espe.andesfin.services.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public List<ProductoDTO> listarProductos() { // [cite: 89, 109]
        return productoService.obtenerActivos().stream().map(p -> {
            ProductoDTO dto = new ProductoDTO();
            dto.setId(p.getId());
            dto.setNombre(p.getNombre());
            dto.setDescripcion(p.getDescripcion());
            dto.setCosto(p.getCosto());
            dto.setPorcentajeRetorno(p.getPorcentajeRetorno());
            dto.setActivo(p.getActivo());
            return dto;
        }).collect(Collectors.toList());
    }
}