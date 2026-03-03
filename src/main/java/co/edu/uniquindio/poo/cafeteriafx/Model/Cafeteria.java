package co.edu.uniquindio.poo.cafeteriafx.Model;

import java.util.ArrayList;
import java.util.List;

public class Cafeteria {

    private String nombre;
    private String nit;
    private List<Producto> productos;
    private List<Cliente> clientes;
    private List<Pedido> pedidos;
    private Recomendacion recomendacion;

    public Cafeteria(String nombre, String nit, Recomendacion recomendacion) {
        this.nombre = nombre;
        this.nit = nit;
        this.recomendacion = recomendacion;
        this.productos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public void registrarProducto(Producto producto) {
        productos.add(producto);
    }

    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public Pedido crearPedido(Cliente cliente, Descuento descuento) {
        Pedido pedido = new Pedido(cliente, descuento);
        pedidos.add(pedido);
        cliente.agregarPedido(pedido);
        return pedido;
    }

    public ReporteVentas generarReporteDiario() {
        return new ReporteVentas(pedidos);
    }

    public Producto recomendarProducto(Cliente cliente) {
        return recomendacion.recomendar(cliente);
    }

}
