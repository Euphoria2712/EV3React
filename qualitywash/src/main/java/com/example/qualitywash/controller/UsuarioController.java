package com.example.qualitywash.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties.Jwt;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.qualitywash.model.model_user;
import com.example.qualitywash.security.JwtUtil;
import com.example.qualitywash.service.UsuarioService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<model_user> crearUsuario(@RequestBody model_user usuario) {
        model_user nuevoUsuario = usuarioService.crearUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarUsuario(
            @PathVariable Long id,
            @RequestBody model_user datosActualizados,
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.substring(7);
        String emailToken = jwtUtil.obtenerEmailToker(token);

        model_user usuarioActualizado = usuarioService.actualizarUsuario(id, datosActualizados, emailToken);
        return ResponseEntity.ok(usuarioActualizado);
    }

    @GetMapping("/obtenerUsuarios")
    public ResponseEntity<List<model_user>> obtenerUsuarios() {

        List<model_user> usuarios = usuarioService.obtenerUsuarios();
        return ResponseEntity.ok(usuarios);

    }

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<?> obtenerUsuarioPorId(@PathVariable Integer id) {
        return ResponseEntity.ok("Usuario con ID: " + id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<model_user> obtenerUsuarioPorId(@PathVariable Long id) {
        model_user usuario = usuarioService.obtenerUsuarioPorId(id);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<model_user> obtenerUsuarioPorEmail(@PathVariable String email) {
        model_user usuario = usuarioService.obtenerUsuarioPorEmail(email);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(usuario);
    }

}
