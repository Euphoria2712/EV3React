package com.example.microservice_contacto.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.microservice_contacto.model.contacto;
import com.example.microservice_contacto.service.contactoService;

@RestController
@RequestMapping("/contactos")
@CrossOrigin(origins = "*")
public class contactoController {

    @Autowired
    private contactoService contactoService;

    @GetMapping
    public ResponseEntity<List<contacto>> obtenerTodosLosContactos() {
        List<contacto> contactos = contactoService.obtenerTodosLosContactos();
        return ResponseEntity.ok(contactos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<contacto> obtenerContactoPorId(@PathVariable Long id) {
        try {
            contacto contacto = contactoService.obtenerContactoPorId(id);
            return ResponseEntity.ok(contacto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}")
    public ResponseEntity<contacto> actualizarContacto(@PathVariable Long id,
            @RequestBody contacto contactoActualizado) {
        try {
            contacto contacto = contactoService.actualizarContacto(id, contactoActualizado);
            return ResponseEntity.ok(contacto);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarContacto(@PathVariable Long id) {
        try {
            contactoService.eliminarContacto(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/marcar-leido")
    public ResponseEntity<contacto> marcarContactoComoLeido(@PathVariable Long id) {
        try {
            contacto contactoExistente = contactoService.marcarComoLeido(id);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/marcar-no-leido")
    public ResponseEntity<contacto> marcarContactoComoNoLeido(@PathVariable Long id) {
        try {
            contacto contactoExistente = contactoService.marcarComoNoLeido(id);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/marcar-solucionado")
    public ResponseEntity<contacto> marcarComoSolucionado(@PathVariable Long id,
            @RequestBody Map<String, String> body) {
        try {
            String respuesta = body.get("respuesta");
            contacto contactoExistente = contactoService.marcarComoSolucionado(id, respuesta);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/marcar-en-proceso")
    public ResponseEntity<contacto> marcarComoEnProceso(@PathVariable Long id) {
        try {
            contacto contactoExistente = contactoService.marcarComoEnProceso(id);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/en-proceso")
    public ResponseEntity<List<contacto>> obtenerContactosEnProceso() {
        List<contacto> contactos = contactoService.obtenerContactoEnProceso();
        return ResponseEntity.ok(contactos);
    }

    @GetMapping("/solucionado")
    public ResponseEntity<List<contacto>> obtenerContactoSolucionados() {
        List<contacto> contactos = contactoService.obtenerContactoSolucionados();
        return ResponseEntity.ok(contactos);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<contacto>> obtenerContactosPorEmail(@PathVariable String email) {
        List<contacto> contactos = contactoService.obtenerContactoPorEmail(email);
        return ResponseEntity.ok(contactos);
    }

    @GetMapping("/no-leidos")
    public ResponseEntity<List<contacto>> obtenerContactosNoLeidos() {
        List<contacto> contactos = contactoService.obtenerContactosNoLeidos();
        return ResponseEntity.ok(contactos);
    }

    @GetMapping("/leidos")
    public ResponseEntity<List<contacto>> obtenerContactosLeidos() {
        List<contacto> contactos = contactoService.obtenerContactosLeidos();
        return ResponseEntity.ok(contactos);
    }

    @PatchMapping("/{id}/responder")
    public ResponseEntity<contacto> responderContacto(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            String respuesta = body.get("respuesta");
            contacto contactoExistente = contactoService.responderContacto(id, respuesta);
            return ResponseEntity.ok(contactoExistente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<contacto> crearContacto(@RequestBody contacto nuevoContacto) {
        contacto creado = contactoService.crearContacto(nuevoContacto);
        return ResponseEntity.ok(creado);
    }
}
