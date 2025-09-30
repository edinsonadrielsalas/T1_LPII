package org.cibertec.controlador;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import org.cibertec.model.Inventario;

public class InventarioJpaController implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private EntityManager em;
	private EntityManagerFactory emf=Persistence.createEntityManagerFactory("LPII_T1_Salas_Edinson");
	
	public InventarioJpaController(EntityManagerFactory emf) {
		this.emf=emf;
	}
	
	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	
	public InventarioJpaController() {
	}
	
    public void registrarInventario(Inventario inventario) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(inventario);
            em.getTransaction().commit();
            System.out.println("Inventario registrado correctamente");
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Error al registrar inventario: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public List<Inventario> findAllInventario() {
        EntityManager em = getEntityManager();
        List<Inventario> lista = null;
        try {
            TypedQuery<Inventario> query = em.createQuery("SELECT i FROM Inventario i", Inventario.class);
            lista = query.getResultList();
        } finally {
            em.close();
        }
        return lista;
    }
    
    public void create(Inventario inv) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(inv);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

}
