package com.tallerwebi.dominio;

import com.tallerwebi.presentacion.CargaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioCargaImpl implements ServicioCarga {

    private final RepositorioCarga repositorioCarga;

    @Autowired
    public ServicioCargaImpl(RepositorioCarga repositorioCarga) {
        this.repositorioCarga = repositorioCarga;
    }

    @Override
    public Boolean guardarCarga(CargaDTO cargaDTO) {
        Carga carga = new Carga(cargaDTO.getCantidadLitros(), cargaDTO.getTipoDeCombustible(), cargaDTO.getPrecioPagado(), cargaDTO.getFechaYHora());
        Carga cargaPersistida = repositorioCarga.guardar(carga);
        if (cargaPersistida.getId()!= null) {
            return true;
        } else {
            return false;
        }
    }


    public RepositorioCarga getRepositorioCarga() {
        return repositorioCarga;
    }
}
