package app.dao;

import app.config.HibernateConfig;
import app.entities.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class PersonImpl implements PersonDAO {

    private final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

    @Override
    public void createPerson(Person person) {
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(person);
        em.getTransaction().commit();
        em.close();
    }
}
