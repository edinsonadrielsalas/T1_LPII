package org.cibertec.controlador;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import org.cibertec.model.Productos;

public class ProductosJpaController implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private EntityManager em;
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("LPII_T1_Salas_Edinson");
	
	public ProductosJpaController(EntityManagerFactory emf) {
		this.emf = emf;
	}
	
	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	
	public ProductosJpaController() {
	}

    public void registrarProducto(Productos producto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(producto);
            em.getTransaction().commit();
            System.out.println("Producto registrado correctamente.");
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Error al registrar producto: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public List<Productos> findAllProductos() {
        EntityManager em = getEntityManager();
        List<Productos> lista = null;
        try {
            TypedQuery<Productos> query = em.createQuery("SELECT p FROM Productos p", Productos.class);
            lista = query.getResultList();
        } finally {
            em.close();
        }
        return lista;
    }

    public Productos findProductoById(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Productos.class, id);
        } finally {
            em.close();
        }
    }
}
