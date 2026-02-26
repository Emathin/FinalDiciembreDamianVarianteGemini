package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.TipoCombustible;

import java.time.LocalDateTime;

public class CargaDTO {

    private Double cantidadLitros;
    private TipoCombustible tipoDeCombustible;
    private Double precioPagado;
    private LocalDateTime fechaYHora;


    public CargaDTO(Double cantidadLitros, TipoCombustible tipoDeCombustible, Double precioPagado, LocalDateTime fechaYHora) {
        this.cantidadLitros = cantidadLitros;
        this.tipoDeCombustible = tipoDeCombustible;
        this.precioPagado = precioPagado;
        this.fechaYHora = fechaYHora;
    }

    public Double getCantidadLitros() {
        return cantidadLitros;
    }

    public void setCantidadLitros(Double cantidadLitros) {
        this.cantidadLitros = cantidadLitros;
    }

    public TipoCombustible getTipoDeCombustible() {
        return tipoDeCombustible;
    }

    public void setTipoDeCombustible(TipoCombustible tipoDeCombustible) {
        this.tipoDeCombustible = tipoDeCombustible;
    }

    public Double getPrecioPagado() {
        return precioPagado;
    }

    public void setPrecioPagado(Double precioPagado) {
        this.precioPagado = precioPagado;
    }

    public LocalDateTime getFechaYHora() {
        return fechaYHora;
    }

    public void setFechaYHora(LocalDateTime fechaYHora) {
        this.fechaYHora = fechaYHora;
    }
}
