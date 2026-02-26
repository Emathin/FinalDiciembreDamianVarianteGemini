package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.ServicioCarga;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ControladorCarga {


    private final ServicioCarga servicioCarga;

    @Autowired
    public ControladorCarga(ServicioCarga servicioCarga) {
        this.servicioCarga = servicioCarga;
    }

    @PostMapping("/guardar")
    public ModelAndView guardarCarga(CargaDTO cargaDTO) {
        ModelAndView mav = new ModelAndView("estadoDeGuardado");
        Boolean resultado = servicioCarga.guardarCarga(cargaDTO);
        if (resultado == true) {
            mav.addObject("mensaje", "Carga guardada exitosamente");
        } else {
            mav.addObject("mensaje", "Error al guardar la carga");
        }
        return mav;
    }
}
