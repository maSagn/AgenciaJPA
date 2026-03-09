
package com.MSanchezProgramacionNCapas.AgenciaJPA.Service;

import com.MSanchezProgramacionNCapas.AgenciaJPA.DAO.IRepositoryAutomovil;
import com.MSanchezProgramacionNCapas.AgenciaJPA.JPA.Agencia;
import com.MSanchezProgramacionNCapas.AgenciaJPA.JPA.Automovil;
import com.MSanchezProgramacionNCapas.AgenciaJPA.JPA.Result;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceAutomovil {
    
    @Autowired
    private IRepositoryAutomovil iRepositoryAutomovil;
    
    public Result GetAll() {
        Result result = new Result();
        
        try {
            
            List<Automovil> automoviles = iRepositoryAutomovil.findAll();
            result.object = automoviles;
            result.correct = true;
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
    
    public Result GetById(int IdAutomovil) {
        Result result = new Result();
        
        try {
            
            Optional automovilFind = iRepositoryAutomovil.findById(IdAutomovil);
            
            if (automovilFind.isPresent()) {
                result.object = automovilFind;
                result.correct = true;
            }
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
    
    public Result Add(Automovil automovil) {
        Result result = new Result();
        
        try {
            
            Automovil savedAutomovil = iRepositoryAutomovil.save(automovil);
            result.object = savedAutomovil;
            result.correct = true;
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
    
    public Result Update(Automovil automovil, int IdAutomovil) {
        Result result = new Result();
        
        try {
            
            Optional<Automovil> automovilFind = iRepositoryAutomovil.findById(IdAutomovil);
            
            if (automovilFind.isPresent()) {
                Automovil automovilExistente = automovilFind.get();
                
                automovilExistente.setModelo(automovil.getModelo());
                automovilExistente.setAnio(automovil.getAnio());
                automovilExistente.setColor(automovil.getColor());
                
                automovilExistente.agencia = new Agencia();
                automovilExistente.agencia.setIdAgencia(automovil.agencia.getIdAgencia());
                
                Automovil updatedAutomovil = iRepositoryAutomovil.save(automovilExistente);
                result.object = updatedAutomovil;
                result.correct = true;
            }
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
    
    public Result Delete(int IdAutomovil) {
        Result result = new Result();
        
        try {
            
            Optional<Automovil> automovilFind = iRepositoryAutomovil.findById(IdAutomovil);
            
            if (automovilFind.isPresent()) {
                iRepositoryAutomovil.deleteById(IdAutomovil);
                result.correct = true;
            }
            
        } catch (Exception ex) {
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        
        return result;
    }
}
