package com.pablo.citas.controller;

import com.pablo.citas.dto.ApiResponse;
import com.pablo.citas.model.CitaMedica;
import com.pablo.citas.service.CitaMedicaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/citas")
public class CitaMedicaController {

    private final CitaMedicaService service;

    public CitaMedicaController(CitaMedicaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> listarCitas() {
        return ResponseEntity.ok(new ApiResponse(true, "Citas obtenidas correctamente", service.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> obtenerCita(@PathVariable int id) {
        CitaMedica cita = service.buscarPorId(id);
        if (cita == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(false, "Cita no encontrada", null));
        }
        return ResponseEntity.ok(new ApiResponse(true, "Cita encontrada", cita));
    }

    @GetMapping("/programar")
    public ResponseEntity<ApiResponse> programar(
            @RequestParam String paciente,
            @RequestParam String especialidad,
            @RequestParam String medico,
            @RequestParam String fecha,
            @RequestParam String hora) {

        String error = service.validarCita(paciente, especialidad, medico, fecha, hora);
        if (error != null) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, error, null));
        }

        CitaMedica nueva = service.programar(paciente, especialidad, medico, fecha, hora);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "Cita programada correctamente", nueva));
    }

    @GetMapping("/cancelar/{id}")
    public ResponseEntity<ApiResponse> cancelar(@PathVariable int id) {
        return service.cancelar(id)
                .<ResponseEntity<ApiResponse>>map(cita -> ResponseEntity.ok(new ApiResponse(true, "Cita cancelada correctamente", cita)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse(false, "Cita no encontrada", null)));
    }

    @GetMapping("/disponibilidad")
    public ResponseEntity<ApiResponse> disponibilidad(
            @RequestParam String especialidad,
            @RequestParam String fecha) {
        return ResponseEntity.ok(new ApiResponse(true, "Disponibilidad consultada correctamente", service.disponibilidad(especialidad, fecha)));
    }
}
