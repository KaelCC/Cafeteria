package co.edu.uniquindio.poo.cafeteriafx.Model;

public class DescuentoCliente implements Descuento {

    @Override
    public double aplicarDescuento(Pedido pedido) {

        if (pedido.getCliente() instanceof Estudiante) {
            return pedido.calcularSubtotal() * 0.10;
        }

        if (pedido.getCliente() instanceof Docente) {
            return pedido.calcularSubtotal() * 0.05;
        }

        return 0;
    }
}