package com.pablo.ordenes.service;

import com.pablo.ordenes.model.OrdenCompra;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class OrdenCompraService {

    private final List<OrdenCompra> ordenes = new ArrayList<>();

    public OrdenCompraService() {
        ordenes.add(new OrdenCompra(1, "Ana Pérez", "Perro", "Alimento Premium", 2, 45990, "CREADA", "2026-03-21"));
        ordenes.add(new OrdenCompra(2, "Luis Soto", "Gato", "Arena sanitaria", 3, 18990, "PAGADA", "2026-03-22"));
        ordenes.add(new OrdenCompra(3, "María Díaz", "Conejo", "Heno natural", 1, 9990, "EN_PREPARACION", "2026-03-23"));
        ordenes.add(new OrdenCompra(4, "Pedro Rojas", "Perro", "Juguete mordedor", 4, 23960, "DESPACHADA", "2026-03-24"));
        ordenes.add(new OrdenCompra(5, "Carla Vega", "Gato", "Snack dental", 2, 12980, "ENTREGADA", "2026-03-24"));
        ordenes.add(new OrdenCompra(6, "Jorge Silva", "Ave", "Semillas", 5, 14950, "CREADA", "2026-03-25"));
        ordenes.add(new OrdenCompra(7, "Paula Muñoz", "Perro", "Correa", 1, 11990, "PAGADA", "2026-03-26"));
        ordenes.add(new OrdenCompra(8, "Diego Torres", "Gato", "Transportadora", 1, 32990, "CREADA", "2026-03-27"));
    }

    public List<OrdenCompra> listar() {
        return ordenes;
    }

    public OrdenCompra buscarPorId(int id) {
        return ordenes.stream()
                .filter(o -> o.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public String obtenerEstado(int id) {
        OrdenCompra orden = buscarPorId(id);
        return orden != null ? orden.getEstado() : null;
    }

    public String validarOrden(String cliente, String mascota, String producto, Integer cantidad, Double montoTotal, String fecha) {
        if (cliente == null || cliente.isBlank()) return "El cliente es obligatorio";
        if (mascota == null || mascota.isBlank()) return "El tipo de mascota es obligatorio";
        if (producto == null || producto.isBlank()) return "El producto es obligatorio";
        if (cantidad == null || cantidad <= 0) return "La cantidad debe ser mayor que cero";
        if (montoTotal == null || montoTotal <= 0) return "El monto total debe ser mayor que cero";
        if (fecha == null || fecha.isBlank()) return "La fecha es obligatoria";
        return null;
    }

    public OrdenCompra crearOrden(String cliente, String mascota, String producto, Integer cantidad, Double montoTotal, String fecha) {
        int nuevoId = ordenes.stream().max(Comparator.comparingInt(OrdenCompra::getId)).map(OrdenCompra::getId).orElse(0) + 1;
        OrdenCompra nueva = new OrdenCompra(nuevoId, cliente, mascota, producto, cantidad, montoTotal, "CREADA", fecha);
        ordenes.add(nueva);
        return nueva;
    }

    public List<OrdenCompra> buscarPorEstado(String estado) {
        return ordenes.stream()
                .filter(o -> o.getEstado().equalsIgnoreCase(estado))
                .toList();
    }

    public Optional<OrdenCompra> cancelarOrden(int id) {
        Optional<OrdenCompra> encontrada = ordenes.stream().filter(o -> o.getId() == id).findFirst();
        encontrada.ifPresent(o -> o.setEstado("CANCELADA"));
        return encontrada;
    }
}
