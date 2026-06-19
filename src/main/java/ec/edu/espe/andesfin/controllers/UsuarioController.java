package ec.edu.espe.andesfin.controllers;

import ec.edu.espe.andesfin.dtos.UsuarioDTO;
import ec.edu.espe.andesfin.models.Usuario;
import ec.edu.espe.andesfin.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public List<UsuarioDTO> listarUsuarios() { // [cite: 88, 94]
        return usuarioService.obtenerTodos().stream().map(u -> {
            UsuarioDTO dto = new UsuarioDTO();
            dto.setId(u.getId());
            dto.setNombre(u.getNombre());
            dto.setEmail(u.getEmail());
            dto.setCapitalDisponible(u.getCapitalDisponible());
            return dto;
        }).collect(Collectors.toList());
    }
}