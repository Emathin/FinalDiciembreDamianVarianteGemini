package com.tallerwebi.infraestructura;

import com.tallerwebi.config.HibernateConfig;
import com.tallerwebi.config.SpringWebConfig;
import com.tallerwebi.dominio.Carga;
import com.tallerwebi.dominio.TipoCombustible;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {HibernateConfig.class, SpringWebConfig.class})
@WebAppConfiguration
@Transactional

public class RepositorioCargaTest {

    @Autowired
    private SessionFactory sessionFactory;

    @Autowired
    private RepositorioCargaImpl repositorioCarga;

    @Test
    public void queSePuedaGuardarUnaCarga() {

        Carga cargaRecibida = new Carga(20.00, TipoCombustible.nafta,
                200.00, LocalDateTime.now());

        Carga cargaGuardada = repositorioCarga.guardar(cargaRecibida);

        assertThat(cargaGuardada.getId(), is(equalTo(1L)));
        assertThat(cargaGuardada.getCantidadLitros(), is(equalTo(cargaRecibida.getCantidadLitros())));
        assertThat(cargaGuardada.getTipoCombustible(), is(equalTo(cargaRecibida.getTipoCombustible())));
        assertThat(cargaGuardada.getPrecioPagado(), is(equalTo(cargaRecibida.getPrecioPagado())));
        assertThat(cargaGuardada.getFechaYHora(), is(equalTo(cargaRecibida.getFechaYHora())));
    }


    public SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
}
