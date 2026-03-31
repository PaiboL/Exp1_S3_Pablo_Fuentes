package com.pablo.ordenes.controller;

import com.pablo.ordenes.dto.ApiResponse;
import com.pablo.ordenes.model.OrdenCompra;
import com.pablo.ordenes.service.OrdenCompraService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ordenes")
public class OrdenCompraController {

    private final OrdenCompraService service;

    public OrdenCompraController(OrdenCompraService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> listarOrdenes() {
        return ResponseEntity.ok(new ApiResponse(true, "Órdenes obtenidas correctamente", service.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> obtenerOrden(@PathVariable int id) {
        OrdenCompra orden = service.buscarPorId(id);
        if (orden == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(false, "Orden no encontrada", null));
        }
        return ResponseEntity.ok(new ApiResponse(true, "Orden encontrada", orden));
    }

    @GetMapping("/estado/{id}")
    public ResponseEntity<ApiResponse> obtenerEstado(@PathVariable int id) {
        String estado = service.obtenerEstado(id);
        if (estado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(false, "No existe una orden con ese ID", null));
        }
        return ResponseEntity.ok(new ApiResponse(true, "Estado consultado correctamente", estado));
    }

    @GetMapping("/crear")
    public ResponseEntity<ApiResponse> crearOrden(
            @RequestParam String cliente,
            @RequestParam String mascota,
            @RequestParam String producto,
            @RequestParam Integer cantidad,
            @RequestParam Double montoTotal,
            @RequestParam String fecha) {

        String error = service.validarOrden(cliente, mascota, producto, cantidad, montoTotal, fecha);
        if (error != null) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, error, null));
        }

        OrdenCompra nueva = service.crearOrden(cliente, mascota, producto, cantidad, montoTotal, fecha);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "Orden creada correctamente", nueva));
    }

    @GetMapping("/cancelar/{id}")
    public ResponseEntity<ApiResponse> cancelarOrden(@PathVariable int id) {
        return service.cancelarOrden(id)
                .<ResponseEntity<ApiResponse>>map(orden -> ResponseEntity.ok(new ApiResponse(true, "Orden cancelada correctamente", orden)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse(false, "Orden no encontrada", null)));
    }

    @GetMapping("/buscar-por-estado")
    public ResponseEntity<ApiResponse> buscarPorEstado(@RequestParam String estado) {
        return ResponseEntity.ok(new ApiResponse(true, "Consulta realizada", service.buscarPorEstado(estado)));
    }
}
