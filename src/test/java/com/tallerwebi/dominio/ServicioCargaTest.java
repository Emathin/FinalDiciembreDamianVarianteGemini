package com.tallerwebi.dominio;

import com.tallerwebi.presentacion.CargaDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.hamcrest.Matchers.is;


@ExtendWith(MockitoExtension.class)
public class ServicioCargaTest {

    @Mock
    private RepositorioCarga repositorioCarga;

    @InjectMocks
    private ServicioCargaImpl servicioCarga;

    @Test
    public void queSePuedaGuardarUnaCarga() {
        CargaDTO cargaRecibidaDTO = new CargaDTO(10.00, TipoCombustible.nafta, 200.00, LocalDateTime.now());
        Carga cargaEsperada = new Carga(cargaRecibidaDTO.getCantidadLitros(), cargaRecibidaDTO.getTipoDeCombustible(), cargaRecibidaDTO.getPrecioPagado(), cargaRecibidaDTO.getFechaYHora());
        cargaEsperada.setId(1L);

        when(repositorioCarga.guardar(any(Carga.class))).thenReturn(cargaEsperada);

        Boolean resultado = servicioCarga.guardarCarga(cargaRecibidaDTO);

        assertThat(resultado, is(equalTo(true)));
        verify(repositorioCarga, times(1)).guardar(any(Carga.class));
    }

    @Test
    public void queNoSePuedaGuardarUnaCarga() {
        CargaDTO cargaRecibidaDTO = new CargaDTO(10.00, TipoCombustible.nafta, 200.00, LocalDateTime.now());
        Carga cargaEsperada = new Carga(cargaRecibidaDTO.getCantidadLitros(), cargaRecibidaDTO.getTipoDeCombustible(), cargaRecibidaDTO.getPrecioPagado(), cargaRecibidaDTO.getFechaYHora());

        when(repositorioCarga.guardar(any(Carga.class))).thenReturn(cargaEsperada);

        Boolean resultado = servicioCarga.guardarCarga(cargaRecibidaDTO);

        assertThat(resultado, is(equalTo(false)));
        verify(repositorioCarga, times(1)).guardar(any(Carga.class));
    }

}
