package com.example.microservice_venta.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.microservice_venta.model.venta;
import com.example.microservice_venta.service.ventaService;

@RequestMapping("/ventas")
@RestController
@CrossOrigin(origins = "*")
public class ventaController {

    @Autowired
    private ventaService ventaService;

    @GetMapping
    public ResponseEntity<List<venta>> obtenerTodasLasVentas() {
        List<venta> ventas = ventaService.obtenerTodaLasVentas();
        return ResponseEntity.ok(ventas);

    }

    @GetMapping("/{id}")
    public ResponseEntity<venta> obtenerVentaPorId(@PathVariable Long id) {
        try {
            venta venta = ventaService.obtenerVentaPorId(id);
            return ResponseEntity.ok(venta);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping
    public ResponseEntity<venta> crearVenta(@RequestBody venta nuevaVenta) {
        try {
            venta ventaCreada = ventaService.crearVenta(nuevaVenta);
            return ResponseEntity.status(HttpStatus.CREATED).body(ventaCreada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<venta> actualizarVenta(@PathVariable Long id, @RequestBody venta ventaActualizada) {
        try {
            venta venta = ventaService.actualizarVenta(id, ventaActualizada);
            return ResponseEntity.ok(venta);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVenta(@PathVariable Long id) {
        try {
            ventaService.eliminarVenta(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<venta>> obtenerVentasPorUsuarioId(@PathVariable Long usuarioId) {
        List<venta> ventas = ventaService.obtenerVentasPorUsuarioId(usuarioId);
        return ResponseEntity.ok(ventas);
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<venta>> obtenerVentasPorProductoId(@PathVariable Long productoId) {
        List<venta> ventas = ventaService.obtenerVentasPorProductoId(productoId);
        return ResponseEntity.ok(ventas);
    }

    @GetMapping("/totalVentas")
    public ResponseEntity<Double> calcularTotalVentas() {
        double totalVentas = ventaService.calcularTotalVentas();
        return ResponseEntity.ok(totalVentas);
    }

    @GetMapping("/contarVentas")
    public ResponseEntity<Long> contarVentas() {
        long cantidadVentas = ventaService.contarVentas();
        return ResponseEntity.ok(cantidadVentas);
    }

}
