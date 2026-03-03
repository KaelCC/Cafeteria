package co.edu.uniquindio.poo.cafeteriafx.Model;

public class RecomendacionHistorial implements Recomendacion {

    @Override
    public Producto recomendar(Cliente cliente) {

        if (cliente.getHistorial().isEmpty()) {
            return null;
        }

        Pedido ultimoPedido = cliente.getHistorial()
                .get(cliente.getHistorial().size() - 1);

        if (ultimoPedido.getItems().isEmpty()) {
            return null;
        }

        return ultimoPedido.getItems().get(0).getProducto();
    }

}