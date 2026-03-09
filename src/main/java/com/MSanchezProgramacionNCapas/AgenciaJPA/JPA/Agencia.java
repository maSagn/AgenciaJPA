
package com.MSanchezProgramacionNCapas.AgenciaJPA.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Agencia {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idagencia")
    private int IdAgencia;
    
    @Column(name = "nombre")
    private String Nombre;

    public int getIdAgencia() {
        return IdAgencia;
    }

    public void setIdAgencia(int IdAgencia) {
        this.IdAgencia = IdAgencia;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }
}
