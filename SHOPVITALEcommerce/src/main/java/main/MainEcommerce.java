package main;

import dao.PedidoDAO;
import model.Producto;
import model.Usuario;
import model.Pedido;
import service.CarritoService;

public class MainEcommerce {

    public static void main(String[] args) {

        CarritoService carrito = new CarritoService();

        // 🔹 PRODUCTOS
        Producto p1 = new Producto();
        p1.setNombre("Producto 1");
        p1.setPrecio(5000);

        Producto p2 = new Producto();
        p2.setNombre("Producto 2");
        p2.setPrecio(3000);

        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);

        carrito.verCarrito();

        // 🔹 USUARIO
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(1); // debe existir en BD


        // 🔹 PROCESAR PEDIDO
        Pedido pedido = carrito.procesarPedido(usuario);
        

// 🔹 GUARDAR EN BD
        PedidoDAO dao = new PedidoDAO();
        dao.guardarPedido(pedido);


        System.out.println("✅ Pedido guardado en la base de datos");
    }
}