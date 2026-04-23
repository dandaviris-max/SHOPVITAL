package main;

import dao.PedidoDAO;
import model.Pedido;
import model.Usuario;

import java.util.Date;

class MainCrearPedido {

    public static void main(String[] args) {

        PedidoDAO dao = new PedidoDAO();

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(3); // ⚠️ ID debe existir en la BD

        Pedido pedido = new Pedido();
        pedido.setFecha(new Date());
        pedido.setTotal(15000);
        pedido.setUsuario(usuario);

        dao.guardarPedido(pedido);

        System.out.println("✅ Pedido creado correctamente");
    }
}