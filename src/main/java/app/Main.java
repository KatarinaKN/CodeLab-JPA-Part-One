package app;

import app.config.HibernateConfig;
import app.dao.PersonImpl;
import app.entities.Person;
import jakarta.persistence.EntityManagerFactory;

public class Main {
    static void main() {

        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

        Person p1 = new Person("Kirsten Karsten", 65);
        Person p2 = new Person("Lærke", 8);

        PersonImpl pImpl = new PersonImpl();

        pImpl.createPerson(p1);
        pImpl.createPerson(p2);

        emf.close();
    }
}
