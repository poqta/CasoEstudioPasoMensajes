package org.example.modelos;

import javax.swing.JOptionPane;

public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void hacerPedido(Cajero cajero, Cocina cocina) {
        JOptionPane.showMessageDialog(null, nombre + " solicita realizar un pedido.");

        Pedido pedido = cajero.recibirPedido(this);

        int cantidadProductos = Integer.parseInt(
                JOptionPane.showInputDialog("¿Cuántos productos desea pedir?")
        );

        for (int i = 1; i <= cantidadProductos; i++) {
            String nombreProducto = JOptionPane.showInputDialog(
                    "Ingrese el nombre del producto #" + i + ":"
            );

            double precioProducto = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese el precio del producto #" + i + ":")
            );

            Producto producto = new Producto(nombreProducto, precioProducto);
            cajero.agregarProducto(pedido, producto);
        }

        JOptionPane.showMessageDialog(null, pedido.mostrarDetalle());

        cajero.enviarACocina(pedido, cocina);

        cajero.notificarCliente(this, pedido);
    }
}
