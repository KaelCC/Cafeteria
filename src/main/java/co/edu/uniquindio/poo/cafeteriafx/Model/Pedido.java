package co.edu.uniquindio.poo.cafeteriafx.Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private Cliente cliente;
    private List<ItemPedido> items;
    private LocalDate fecha;
    private Descuento descuento;
    private static final double IMPUESTO = 0.19;

    public Pedido(Cliente cliente, Descuento descuento) {
        this.cliente = cliente;
        this.descuento = descuento;
        this.items = new ArrayList<>();
        this.fecha = LocalDate.now();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        items.add(new ItemPedido(producto, cantidad));
    }

    public double calcularSubtotal() {

        double subtotal = 0;

        for (ItemPedido item : items) {
            subtotal += item.calcularTotal();
        }

        return subtotal;
    }

    public double calcularTotal() {
        double subtotal = calcularSubtotal();
        double impuesto = subtotal * IMPUESTO;
        double descuentoAplicado = descuento.aplicarDescuento(this);
        return subtotal + impuesto - descuentoAplicado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemPedido> getItems() {
        return items;
    }

    public void setItems(List<ItemPedido> items) {
        this.items = items;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Descuento getDescuento() {
        return descuento;
    }

    public void setDescuento(Descuento descuento) {
        this.descuento = descuento;
    }
}