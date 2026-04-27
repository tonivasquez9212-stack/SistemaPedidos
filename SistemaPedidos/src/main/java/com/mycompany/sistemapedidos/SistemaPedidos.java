/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemapedidos;

/**
 *
 * @author Toni
 */
public class SistemaPedidos {
    public static void main(String[] args) {

        GestorPedidos gestor = new GestorPedidos();

        Pedido pedido1 = new Pedido();

        Plato p1 = new Plato("Arroz con pollo", 15);
        Plato p2 = new Plato("Ceviche", 20);

        pedido1.agregarDetalle(new DetallePedido(p1, 2));
        pedido1.agregarDetalle(new DetallePedido(p2, 1));

        gestor.agregarPedido(pedido1);

        gestor.listarPedidos();
    }
}
