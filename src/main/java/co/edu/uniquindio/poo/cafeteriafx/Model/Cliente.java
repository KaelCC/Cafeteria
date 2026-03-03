package co.edu.uniquindio.poo.cafeteriafx.Model;

import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    protected String nombre;
    protected String cedula;
    protected List<Pedido> historialPedidos;

    public Cliente(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.historialPedidos = new ArrayList<>();
    }

    public void agregarPedido(Pedido pedido) {
        historialPedidos.add(pedido);
    }

    public List<Pedido> getHistorial() {
        return historialPedidos;
    }

    public String getNombre() {
        return nombre;
    }
}
