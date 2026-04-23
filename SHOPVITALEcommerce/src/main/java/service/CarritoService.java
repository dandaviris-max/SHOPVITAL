package service;

import dao.PedidoDAO;
import model.Producto;
import model.Pedido;
import model.Usuario;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CarritoService {

    private List<Producto> carrito = new ArrayList<>();

    public void agregarProducto(Producto p) {
        carrito.add(p);
        System.out.println("🛒 Producto agregado: " + p.getNombre());
    }

    public void verCarrito() {
        double total = 0;

        for (Producto p : carrito) {
            System.out.println(p.getNombre() + " - $" + p.getPrecio());
            total += p.getPrecio();
        }

        System.out.println("TOTAL: $" + total);
    }

    public Pedido procesarPedido(Usuario usuario) {

        Pedido pedido = new Pedido();
        pedido.setFecha(new Date());

        double total = carrito.stream().mapToDouble(Producto::getPrecio).sum();
        pedido.setTotal(total);
        pedido.setUsuario(usuario);

        carrito.clear();

        return pedido;
    }
}