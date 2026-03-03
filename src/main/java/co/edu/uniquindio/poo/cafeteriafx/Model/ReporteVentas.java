package co.edu.uniquindio.poo.cafeteriafx.Model;

import java.util.List;

public class ReporteVentas {
    private List<Pedido> pedidosDelDia;

    public ReporteVentas(List<Pedido> pedidosDelDia) {
        this.pedidosDelDia = pedidosDelDia;
    }

    public double calcularTotalVentas() {

        double total = 0;

        for (Pedido pedido : pedidosDelDia) {
            total += pedido.calcularTotal();
        }

        return total;
    }

    public String generarResumen() {
        return "Total ventas: " + calcularTotalVentas();
    }
}
