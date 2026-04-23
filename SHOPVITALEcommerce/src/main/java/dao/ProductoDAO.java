
package dao;

import model.Producto;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class ProductoDAO {

    public void guardarProducto(Producto producto) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.save(producto);

            transaction.commit();

            System.out.println("Producto guardado correctamente");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        }
    }


    public List<Producto> listarProductos() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Producto> lista = session.createQuery("from Producto", Producto.class).list();

        session.close();

        return lista;
    }


    public void actualizarProducto(Producto producto) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.update(producto);

        transaction.commit();
        session.close();

        System.out.println("Producto actualizado correctamente");
    }

    public Producto obtenerProducto(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Producto producto = null;

        try {
            producto = session.get(Producto.class, id);
        } finally {
            session.close();
        }

        return producto;
    }

    public void eliminarProducto(int idProducto) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            Producto producto = session.get(Producto.class, idProducto);

            if (producto != null) {

                session.delete(producto);
                System.out.println(" Producto eliminado");

            } else {
                System.out.println(" Producto no existe");
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) transaction.rollback();

            e.printStackTrace();

        } finally {

            session.close();
        }
    }
}