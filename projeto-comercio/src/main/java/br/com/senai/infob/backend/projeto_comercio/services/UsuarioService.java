package br.com.senai.infob.backend.projeto_comercio.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_comercio.models.Usuario;


@Service
public class UsuarioService{
    
    @Autowired
    private UsuarioService usuarioService;


    public Usuario cadastrar(Usuario usuario) {
        return usuarioService.cadastrar(usuario);
    }
}
