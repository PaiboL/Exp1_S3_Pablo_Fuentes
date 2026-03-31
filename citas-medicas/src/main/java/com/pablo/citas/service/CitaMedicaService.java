package com.pablo.citas.service;

import com.pablo.citas.model.CitaMedica;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CitaMedicaService {

    private final List<CitaMedica> citas = new ArrayList<>();

    public CitaMedicaService() {
        citas.add(new CitaMedica(1, "Camila Soto", "Medicina General", "Dr. López", "2026-03-31", "09:00", "PROGRAMADA"));
        citas.add(new CitaMedica(2, "Tomás Vera", "Pediatría", "Dra. Muñoz", "2026-03-31", "10:00", "PROGRAMADA"));
        citas.add(new CitaMedica(3, "Elena Díaz", "Dermatología", "Dr. Rivas", "2026-03-31", "11:00", "PROGRAMADA"));
        citas.add(new CitaMedica(4, "Matías Pérez", "Traumatología", "Dr. Castro", "2026-03-31", "12:00", "PROGRAMADA"));
        citas.add(new CitaMedica(5, "Josefa León", "Ginecología", "Dra. Flores", "2026-04-01", "09:30", "PROGRAMADA"));
        citas.add(new CitaMedica(6, "Martín Silva", "Odontología", "Dr. Molina", "2026-04-01", "10:30", "PROGRAMADA"));
        citas.add(new CitaMedica(7, "Valentina Rojas", "Cardiología", "Dr. Vega", "2026-04-01", "11:30", "PROGRAMADA"));
        citas.add(new CitaMedica(8, "Benjamín Torres", "Neurología", "Dra. Araya", "2026-04-01", "12:30", "PROGRAMADA"));
    }

    public List<CitaMedica> listar() {
        return citas;
    }

    public CitaMedica buscarPorId(int id) {
        return citas.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public String validarCita(String paciente, String especialidad, String medico, String fecha, String hora) {
        if (paciente == null || paciente.isBlank()) return "El paciente es obligatorio";
        if (especialidad == null || especialidad.isBlank()) return "La especialidad es obligatoria";
        if (medico == null || medico.isBlank()) return "El médico es obligatorio";
        if (fecha == null || fecha.isBlank()) return "La fecha es obligatoria";
        if (hora == null || hora.isBlank()) return "La hora es obligatoria";

        boolean ocupada = citas.stream().anyMatch(c ->
                c.getMedico().equalsIgnoreCase(medico)
                        && c.getFecha().equalsIgnoreCase(fecha)
                        && c.getHora().equalsIgnoreCase(hora)
                        && !c.getEstado().equalsIgnoreCase("CANCELADA"));

        if (ocupada) return "Ese horario ya se encuentra ocupado para el médico indicado";
        return null;
    }

    public CitaMedica programar(String paciente, String especialidad, String medico, String fecha, String hora) {
        int nuevoId = citas.stream().max(Comparator.comparingInt(CitaMedica::getId)).map(CitaMedica::getId).orElse(0) + 1;
        CitaMedica cita = new CitaMedica(nuevoId, paciente, especialidad, medico, fecha, hora, "PROGRAMADA");
        citas.add(cita);
        return cita;
    }

    public Optional<CitaMedica> cancelar(int id) {
        Optional<CitaMedica> encontrada = citas.stream().filter(c -> c.getId() == id).findFirst();
        encontrada.ifPresent(c -> c.setEstado("CANCELADA"));
        return encontrada;
    }

    public List<String> disponibilidad(String especialidad, String fecha) {
        List<String> base = new ArrayList<>(List.of("09:00", "10:00", "11:00", "12:00", "15:00", "16:00"));
        List<String> ocupados = citas.stream()
                .filter(c -> c.getEspecialidad().equalsIgnoreCase(especialidad))
                .filter(c -> c.getFecha().equalsIgnoreCase(fecha))
                .filter(c -> !c.getEstado().equalsIgnoreCase("CANCELADA"))
                .map(CitaMedica::getHora)
                .toList();
        return base.stream().filter(h -> !ocupados.contains(h)).collect(Collectors.toList());
    }
}
