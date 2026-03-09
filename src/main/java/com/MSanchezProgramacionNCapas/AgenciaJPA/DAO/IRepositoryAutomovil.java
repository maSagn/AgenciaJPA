
package com.MSanchezProgramacionNCapas.AgenciaJPA.DAO;

import com.MSanchezProgramacionNCapas.AgenciaJPA.JPA.Automovil;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRepositoryAutomovil extends JpaRepository<Automovil, Integer> {
    
}
