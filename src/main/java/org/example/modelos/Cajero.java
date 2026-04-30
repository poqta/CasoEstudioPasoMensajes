package org.example.modelos;

import javax.swing.JOptionPane;

public class Cajero {
    private String nombre;

    public Cajero(String nombre) {
        this.nombre = nombre;
    }

    public Pedido recibirPedido(Cliente cliente) {
        JOptionPane.showMessageDialog(
                null,
                "Cajero " + nombre + " recibio el pedido del cliente " + cliente.getNombre() + "."
        );

        return crearPedido();
    }

    public Pedido crearPedido() {
        JOptionPane.showMessageDialog(null, "Cajero " + nombre + " crea un nuevo pedido.");
        return new Pedido();
    }

    public void agregarProducto(Pedido pedido, Producto producto) {
        pedido.agregarProducto(producto);

        JOptionPane.showMessageDialog(
                null,
                "Cajero " + nombre + " agrega el producto: " + producto.getNombre()
        );
    }

    public void enviarACocina(Pedido pedido, Cocina cocina) {
        JOptionPane.showMessageDialog(
                null,
                "Cajero " + nombre + " envio el pedido a la cocina."
        );

        cocina.prepararPedido(pedido);
    }

    public void notificarCliente(Cliente cliente, Pedido pedido) {
        JOptionPane.showMessageDialog(
                null,
                "Cajero " + nombre + " notifica al cliente " + cliente.getNombre()
                        + " que su pedido está " + pedido.getEstado() + "."
        );

        JOptionPane.showMessageDialog(
                null,
                "Gracias por su compra, " + cliente.getNombre() + ".\n\n"
                        + pedido.mostrarDetalle()
        );
    }
}
