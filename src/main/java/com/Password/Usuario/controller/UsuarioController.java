package com.Password.Usuario.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import lombok.RequiredArgsConstructor;
import com.Password.Usuario.model.UsuarioService;
import com.Password.Usuario.model.UsuarioDto;
import java.util.List;


@Controller
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("usuarios", usuarioService.ListarUsuarios());
        return "index";
    }

    @GetMapping("/usuarios/listar")
    @ResponseBody
    public List<UsuarioDto> listarUsuarios() {
        return usuarioService.ListarUsuarios();
    }

}
