/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemapedidos;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Toni
 */
public class Pedido {


    private List<DetallePedido> detalles = new ArrayList<>();

    public void agregarDetalle(DetallePedido detalle) {
        detalles.add(detalle);
    }

    public boolean estaVacio() {
        return detalles.isEmpty();
    }

    public double calcularTotal() {
        if (estaVacio()) {
            throw new IllegalStateException("Pedido vacío");
        }

        double total = 0;
        for (DetallePedido d : detalles) {
            total += d.calcularSubtotal();
        }
        return total;
    }

    public void mostrar() {
        for (DetallePedido d : detalles) {
            System.out.println(d);
        }
        System.out.println("Total: " + calcularTotal());
    }
}
    
