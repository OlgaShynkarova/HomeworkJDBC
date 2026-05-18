package com.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class AnimalHelper {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("animalPU");
    public void create(Animal animal) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(animal);
        em.getTransaction().commit();
        em.close();
    }

    public Animal read(int id) {
        EntityManager em = emf.createEntityManager();
        Animal animal = em.find(Animal.class, id);
        em.close();
        return animal;
    }

    public List<Animal> readAll() {
        EntityManager em = emf.createEntityManager();
        List<Animal> animals = em.createQuery("from Animal", Animal.class).getResultList();
        em.close();
        return animals;
    }

    public void update(Animal animal) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(animal);
        em.getTransaction().commit();
        em.close();
    }

    public void delete(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Animal animal = em.find(Animal.class, id);
        if (animal != null) {
            em.remove(animal);
        }
        em.getTransaction().commit();
        em.close();
    }
}