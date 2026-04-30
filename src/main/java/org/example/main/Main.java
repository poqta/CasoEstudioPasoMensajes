package org.example.main;

import org.example.modelos.Cajero;
import org.example.modelos.Cliente;
import org.example.modelos.Cocina;
import org.example.modelos.Pedido;


import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(
                null,
                "Sistema de Pedido-Cafetería"
        );

        String nombreCliente = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
        String nombreCajero = JOptionPane.showInputDialog("Ingrese el nombre del cajero:");

        Cliente cliente = new Cliente(nombreCliente);
        Cajero cajero = new Cajero(nombreCajero);
        Cocina cocina = new Cocina();

        cliente.hacerPedido(cajero, cocina);

        JOptionPane.showMessageDialog(null, "Fin del pedido");



    }
}