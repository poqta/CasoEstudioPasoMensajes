package org.example.modelos;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Pedido {
    private ArrayList<Producto> productos;
    private String estado;

    public Pedido() {
        productos = new ArrayList<>();
        estado = "Creado";
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
        JOptionPane.showMessageDialog(null, "El estado del pedido cambió a: " + estado);
    }

    public String getEstado() {
        return estado;
    }

    public double calcularTotal() {
        double total = 0;

        for (Producto producto : productos) {
            total += producto.getPrecio();
        }

        return total;
    }

    public String mostrarDetalle() {
        String detalle = "Detalle del pedido\n";
        detalle += "-------------------------\n";

        for (Producto producto : productos) {
            detalle += producto.getNombre() + " - ₡" + producto.getPrecio() + "\n";
        }

        detalle += "-------------------------\n";
        detalle += "Total: ₡" + calcularTotal() + "\n";
        detalle += "Estado: " + estado;

        return detalle;
    }
}