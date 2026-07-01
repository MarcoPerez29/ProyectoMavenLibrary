package org.library.app.factory;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ConnectionFactory {

    private static EntityManagerFactory managerFactory;

    static {
        managerFactory = Persistence.createEntityManagerFactory("library-db");
    }

    public static EntityManager getEntityManager() {
        return managerFactory.createEntityManager();
    }
}
