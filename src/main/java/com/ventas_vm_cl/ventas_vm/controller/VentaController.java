package com.ventas_vm_cl.ventas_vm.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ventas_vm_cl.ventas_vm.model.Venta;
import com.ventas_vm_cl.ventas_vm.service.VentaService;

@RestController
@RequestMapping("/api/v1/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    // Obtener todas las ventas
    @GetMapping
    public ResponseEntity<List<Venta>> listarTodas() {
        List<Venta> ventas = ventaService.findAll();
        return new ResponseEntity<>(ventas, HttpStatus.OK);
    }

    // Obtener una venta por ID
    @GetMapping("/{id}")
    public ResponseEntity<Venta> buscarPorId(@PathVariable Integer id) {
        try {
            Venta venta = ventaService.findById(id);
            return ResponseEntity.ok(venta);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // Guardar una nueva venta (Retorna 201 Created)
    @PostMapping
    public ResponseEntity<Venta> guardar(@RequestBody Venta venta) {
        Venta nuevaVenta = ventaService.save(venta);
        return new ResponseEntity<>(nuevaVenta, HttpStatus.CREATED);
    }

    // Eliminar una venta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        try {
            ventaService.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // Historial por RUT (Ordenado por fecha)
    @GetMapping("/historial/{rutCliente}")
    public ResponseEntity<List<Venta>> obtenerHistorial(@PathVariable String rutCliente) {
        List<Venta> historial = ventaService.obtenerHistorialPorRut(rutCliente);
        if (historial.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(historial);
    }

    // Buscar una venta específica por RUT
    @GetMapping("/cliente/{rutCliente}")
    public ResponseEntity<Venta> buscarPorRut(@PathVariable String rutCliente) {
        Venta venta = ventaService.findByRutCliente(rutCliente);
        if (venta == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(venta);
    }
}