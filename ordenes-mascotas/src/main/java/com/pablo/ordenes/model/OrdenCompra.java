package com.pablo.ordenes.model;

public class OrdenCompra {
    private int id;
    private String cliente;
    private String mascota;
    private String producto;
    private int cantidad;
    private double montoTotal;
    private String estado;
    private String fecha;

    public OrdenCompra() {
    }

    public OrdenCompra(int id, String cliente, String mascota, String producto, int cantidad, double montoTotal, String estado, String fecha) {
        this.id = id;
        this.cliente = cliente;
        this.mascota = mascota;
        this.producto = producto;
        this.cantidad = cantidad;
        this.montoTotal = montoTotal;
        this.estado = estado;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getMascota() { return mascota; }
    public void setMascota(String mascota) { this.mascota = mascota; }
    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { this.montoTotal = montoTotal; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
