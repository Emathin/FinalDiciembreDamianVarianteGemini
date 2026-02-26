package com.tallerwebi.dominio;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Carga{

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private Double cantidadLitros;
    private TipoCombustible tipoCombustible;
    private Double precioPagado;
    private LocalDateTime fechaYHora;

    public Carga(Double cantidadLitros, TipoCombustible tipoCombustible, Double precioPagado, LocalDateTime fechaYHora) {
        this.cantidadLitros = cantidadLitros;
        this.tipoCombustible = tipoCombustible;
        this.precioPagado = precioPagado;
        this.fechaYHora = fechaYHora;
    }

    public Carga() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getCantidadLitros() {
        return cantidadLitros;
    }

    public void setCantidadLitros(Double cantidadLitros) {
        this.cantidadLitros = cantidadLitros;
    }

    public TipoCombustible getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(TipoCombustible tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public Double getPrecioPorLitro() {
        return precioPagado;
    }

    public void setPrecioPorLitro(Double precioPorLitro) {
        this.precioPagado = precioPorLitro;
    }

    public LocalDateTime getFechaHora() {
        return fechaYHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaYHora = fechaHora;
    }
}
