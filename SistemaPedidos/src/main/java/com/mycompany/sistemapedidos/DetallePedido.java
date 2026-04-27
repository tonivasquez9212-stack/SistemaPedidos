/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemapedidos;

/**
 *
 * @author Toni
 */
public class DetallePedido {
    private Plato plato;
    private int cantidad;

    public DetallePedido(Plato plato, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida");
        }

        this.plato = plato;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return plato.getPrecio() * cantidad;
    }

    public String toString() {
        return plato.getNombre() + " x" + cantidad + " = " + calcularSubtotal();
    }
}
    

