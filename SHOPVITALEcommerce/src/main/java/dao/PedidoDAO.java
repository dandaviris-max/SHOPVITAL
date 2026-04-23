package dao;

import model.Pedido;
import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class PedidoDAO {

    // CREATE
    public void guardarPedido(Pedido pedido) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.save(pedido);

            transaction.commit();

            System.out.println("Pedido guardado correctamente");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }



    public List<Pedido> listarPedidos() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Pedido> lista = session.createQuery("from Pedido", Pedido.class).list();

        session.close();

        return lista;
    }
    public void actualizarPedido(Pedido pedido) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.update(pedido);

            transaction.commit();

            System.out.println("Pedido actualizado correctamente");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println(" Error al actualizar pedido");
            e.printStackTrace();
        }
    }
    public Pedido obtenerPedido(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Pedido pedido = null;

        try {

            pedido = session.get(Pedido.class, id);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            session.close();

        }

        return pedido;
    }
    //DELETE
    public void eliminarPedido(int idPedido) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            Pedido pedido = session.get(Pedido.class, idPedido);

            if (pedido != null) {

                session.delete(pedido);

                System.out.println("Pedido eliminado correctamente");

            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }
}