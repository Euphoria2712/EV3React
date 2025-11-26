package com.example.microservice_gestionproducto.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;

import com.example.microservice_gestionproducto.model.producto;
import com.example.microservice_gestionproducto.service.productoService;


@RestController
@RequestMapping("/api/productos")
public class productoController {

    @Autowired
    private productoService ProductoService;

    @GetMapping
    public ResponseEntity<List<producto>> obtenerProductos() {
        List<producto> productos = ProductoService.obtenerProductos();
        return ResponseEntity.ok(productos);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<producto> crearProducto(@RequestBody producto Producto) {
        producto nuevoProducto = ProductoService.crearProducto(Producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<producto> buscaProductoPorId(@PathVariable Long id) {
        producto buscaProducto = ProductoService.buscaProductoPorId(id);
        return ResponseEntity.ok(buscaProducto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<producto> actualizarProducto(@PathVariable Long id, @RequestBody producto ProductoActualizado) {
        producto productoActualizado = ProductoService.actualizarProductod(id, ProductoActualizado);
        return ResponseEntity.ok(productoActualizado);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        ProductoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
