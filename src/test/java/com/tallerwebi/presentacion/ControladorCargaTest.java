package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.ServicioCarga;
import com.tallerwebi.dominio.TipoCombustible;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class ControladorCargaTest {

    @Mock
    private ServicioCarga servicioCarga;

    @InjectMocks
    private ControladorCarga controladorCarga;

    @Test
    public void queSiSePuedaGuardarUnaCarga() {
        CargaDTO cargaDTO = new CargaDTO(10.00, TipoCombustible.nafta, 200.00, LocalDateTime.now());

        when(servicioCarga.guardarCarga(any(CargaDTO.class))).thenReturn(true);

        ModelAndView mav = controladorCarga.guardarCarga(cargaDTO);

        assertThat(mav.getViewName(),is(equalTo("estadoDeGuardado")));
        assertThat(mav.getModel().size(),is(equalTo(1)));
        assertThat(mav.getModel().get("mensaje"), is(equalTo("Carga guardada exitosamente")));
        verify(servicioCarga, times(1)).guardarCarga(any(CargaDTO.class));
    }

    @Test
    public void queNoSePuedaGuardarUnaCarga() {
        CargaDTO cargaDTO = new CargaDTO(10.00, TipoCombustible.nafta, 200.00, LocalDateTime.now());

        when(servicioCarga.guardarCarga(any(CargaDTO.class))).thenReturn(false);

        ModelAndView mav = controladorCarga.guardarCarga(cargaDTO);

        assertThat(mav.getViewName(),is(equalTo("estadoDeGuardado")));
        assertThat(mav.getModel().size(),is(equalTo(1)));
        assertThat(mav.getModel().get("mensaje"), is(equalTo("Error al guardar la carga")));
        verify(servicioCarga, times(1)).guardarCarga(any(CargaDTO.class));
    }
}
