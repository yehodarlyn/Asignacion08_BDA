/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jpatienda.models;

import jakarta.persistence.*;
import org.hibernate.persister.entity.mutation.EntityTableMapping;

/**
 *
 * @author jonyco
 */
public class ProductoDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("TiendaPU");

    public void insertar(Producto p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        em.close();
    }

    public Producto buscar(Long id) {
        EntityManager em = emf.createEntityManager();
        Producto p = em.find(Producto.class, id);
        em.close();
        return p;
    }

    public void actualizar(Producto p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(p);
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(Long id) {
        EntityManager em = emf.createEntityManager();
        Producto p = em.find(Producto.class, id);
        if (p != null) {
            em.getTransaction().begin();
            em.remove(p);
            em.getTransaction().commit();
        }
        em.close();
    }

    
    public java.util.List<Producto> listar() {
        EntityManager em = emf.createEntityManager();
        java.util.List<Producto> productos = em.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
        em.close();
        return productos;
    }
}
