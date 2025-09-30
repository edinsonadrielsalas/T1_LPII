package org.cibertec.controlador;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import org.cibertec.model.Categoria;

public class CategoriaJpaController implements Serializable{
	private static final long serialVersionUID = 1L;
	private EntityManager em;
	private EntityManagerFactory emf=Persistence.createEntityManagerFactory("LPII_T1_Salas_Edinson");
	
	public CategoriaJpaController(EntityManagerFactory emf) {
		this.emf=emf;
	}
	
	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	
	public CategoriaJpaController() {
	}
	
	
    public void registrarCategoria(Categoria categoria) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(categoria);
            em.getTransaction().commit();
            System.out.println("Categoría registrada correctamente");
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Error al registrar categoría: " + e.getMessage());
        } finally {
            em.close();
        }
    }

   
    public List<Categoria> findAllCategoria() {
        EntityManager em = getEntityManager();
        List<Categoria> lista = null;
        try {
            TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c", Categoria.class);
            lista = query.getResultList();
        } finally {
            em.close();
        }
        return lista;
    }
	
}
