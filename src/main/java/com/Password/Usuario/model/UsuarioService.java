package com.Password.Usuario.model;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRespository usuarioRespository;

    public List<UsuarioDto> ListarUsuarios(){

        List<UsuarioEntity> usuarios = usuarioRespository.findAll();

        List<UsuarioDto> respuesta = new ArrayList<>();

        for (UsuarioEntity usuario : usuarios) {
            UsuarioDto usuarioDto = new UsuarioDto();
            usuarioDto.setNombre(usuario.getNombre());
            usuarioDto.setEmail(usuario.getEmail());

            respuesta.add(usuarioDto);
        }

        return respuesta;
    }
    
} 
