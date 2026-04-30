package org.example.modelos;

import javax.swing.JOptionPane;

public class Cocina {
    public void prepararPedido(Pedido pedido) {
        JOptionPane.showMessageDialog(null, "La cocina recibe el pedido.");

        pedido.cambiarEstado("En preparación");

        JOptionPane.showMessageDialog(null, "La cocina está preparando el pedido...");

        pedido.cambiarEstado("Listo");

        JOptionPane.showMessageDialog(null, "La cocina terminó el pedido.");
    }
}