package co.edu.uniquindio.poo.cafeteriafx.Model;

import java.util.ArrayList;
import java.util.List;

public class Combo extends Producto {

    private List<Producto> productosIncluidos;

    public Combo(String nombre) {
        super(nombre, 0);
        this.productosIncluidos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productosIncluidos.add(producto);
    }

    @Override
    public double getPrecio() {

        double total = 0;

        for (Producto producto : productosIncluidos) {
            total += producto.getPrecio();
        }

        return total;
    }
}