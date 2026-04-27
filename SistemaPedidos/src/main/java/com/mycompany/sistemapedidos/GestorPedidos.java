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
public class GestorPedidos {
        private  List<Pedido> pedidos = new ArrayList<>();

    public void agregarPedido(Pedido p) {
        pedidos.add(p);
    }

    public void listarPedidos() {
        int i = 1;
        for (Pedido p : pedidos) {
            System.out.println("Pedido #" + i);
            p.mostrar();
            i++;
        }
    }
    
}
