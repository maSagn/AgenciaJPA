
package com.MSanchezProgramacionNCapas.AgenciaJPA.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Automovil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idautomovil")
    private int IdAutomovil;
    
    @Column(name = "modelo")
    private String Modelo;
    
    @Column(name = "anio")
    private String Anio;
    
    @Column(name = "color")
    private String Color;
    
    @ManyToOne
    @JoinColumn(name = "idagencia", nullable = false)
    public Agencia agencia;

    public int getIdAutomovil() {
        return IdAutomovil;
    }

    public void setIdAutomovil(int IdAutomovil) {
        this.IdAutomovil = IdAutomovil;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }

    public String getAnio() {
        return Anio;
    }

    public void setAnio(String Anio) {
        this.Anio = Anio;
    }

    public String getColor() {
        return Color;
    }

    public void setColor(String Color) {
        this.Color = Color;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }
}
