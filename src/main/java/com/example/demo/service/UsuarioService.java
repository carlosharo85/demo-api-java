package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UsuarioRequestDTO;
import com.example.demo.dto.UsuarioResponseDTO;
import com.example.demo.exception.UsuarioNotFoundException;
import com.example.demo.model.Usuario;


@Service
public class UsuarioService {

    private static final Logger logger = LoggerFactory.getLogger(UsuarioService.class);
    private Map<Long, Usuario> usuarios = new HashMap<>();
    private Long contadorId = 0L;


    public List<UsuarioResponseDTO> getAllUsers() {
        List<UsuarioResponseDTO> list = new ArrayList<>();

        for (Usuario usuario : usuarios.values()) {
            list.add(new UsuarioResponseDTO(usuario.getId(), usuario.getName(), usuario.getEmail()));
        }

        return list;
    }


    public UsuarioResponseDTO getUserById(Long id) {
        logger.info("Searching user by id {}", id);

        Usuario usuario = usuarios.get(id);

        if (usuario == null) {
            logger.warn("User not found with id {}", id);
            throw new UsuarioNotFoundException("User not found");
        }

        return new UsuarioResponseDTO(usuario.getId(), usuario.getName(), usuario.getEmail());
    }


    public UsuarioResponseDTO createUser(UsuarioRequestDTO request) {
        logger.info("Created user with email {}", request.getEmail());
        contadorId++;

        Usuario usuario = new Usuario();
        usuario.setId(contadorId);
        usuario.setName(request.getName());
        usuario.setEmail(request.getEmail());

        usuarios.put(contadorId, usuario);
        logger.info("Created user with id {}", contadorId);

        return new UsuarioResponseDTO(contadorId, usuario.getName(), usuario.getEmail());
    }


    public void deleteUser(Long id) {
        logger.info("User delete with id {}", id);
        usuarios.remove(id);
    }
}
