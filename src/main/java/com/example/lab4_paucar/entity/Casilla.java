package com.example.lab4_paucar.entity;

import jakarta.persistence.*;
import org.springframework.data.geo.Point;

@Entity
public class Casilla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAPI")
    private Integer idCasilla;

    @Column(name = "coordenada", nullable = false)
    private Point coordenada;

    @Column(name = "color", nullable = false, length = 20)
    private String color;

    @Column(name = "oculto")
    private Boolean oculto;

    @Column(name = "entidad")
    private char entidad;


    public Casilla(Boolean oculto, Point coordenada) {
        this.oculto = oculto;
        this.coordenada = coordenada;
    }

    public Casilla() {
    }

    public Casilla(Integer idCasilla, Point coordenada, String color, Boolean oculto, char entidad) {
        this.idCasilla = idCasilla;
        this.coordenada = coordenada;
        this.color = color;
        this.oculto = oculto;
        this.entidad = entidad;
    }

    public Integer getIdCasilla() {
        return idCasilla;
    }
    public void setIdCasilla(Integer idCasilla) {
        this.idCasilla = idCasilla;
    }

    public Point getCoordenada() {
        return coordenada;
    }
    public void setCoordenada(Point coordenada) {
        this.coordenada = coordenada;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getOculto() {
        return oculto;
    }
    public void setOculto(Boolean oculto) {
        this.oculto = oculto;
    }

    public char getEntidad() {
        return entidad;
    }
    public void setEntidad(char entidad) {
        this.entidad = entidad;
    }
}
