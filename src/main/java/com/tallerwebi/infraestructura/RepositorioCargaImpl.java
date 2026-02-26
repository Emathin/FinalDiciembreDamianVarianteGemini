package com.tallerwebi.infraestructura;

import com.tallerwebi.dominio.Carga;
import com.tallerwebi.dominio.RepositorioCarga;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class RepositorioCargaImpl implements RepositorioCarga {


    private final SessionFactory sessionFactory;

    @Autowired
    public RepositorioCargaImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Carga guardar(Carga carga) {
        Session session = this.sessionFactory.openSession();
        session.beginTransaction();
        session.save(carga);
        session.getTransaction().commit();
        session.close();
        return carga;
    }


    public SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
