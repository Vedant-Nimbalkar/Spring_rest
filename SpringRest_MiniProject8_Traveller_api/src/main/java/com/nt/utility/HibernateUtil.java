package com.nt.utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.nt.entity.TravellerEntity;

public class HibernateUtil {

    private static SessionFactory factory;

    static {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(TravellerEntity.class)
                .buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }
}
