
package com.MSanchezProgramacionNCapas.AgenciaJPA.RestController;

import com.MSanchezProgramacionNCapas.AgenciaJPA.JPA.Automovil;
import com.MSanchezProgramacionNCapas.AgenciaJPA.JPA.Result;
import com.MSanchezProgramacionNCapas.AgenciaJPA.Service.ServiceAutomovil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("automovilapi")
public class AutomovilRestController {
    
    @Autowired
    private ServiceAutomovil serviceAutomovil;
    
    @GetMapping
    public ResponseEntity GetAll() {
        Result result = serviceAutomovil.GetAll();
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/{IdAutomovil}")
    public ResponseEntity GetById(@PathVariable int IdAutomovil) {
        Result result = serviceAutomovil.GetById(IdAutomovil);
        return ResponseEntity.ok(result);
    }
    
    @PostMapping
    public ResponseEntity Add(@RequestBody Automovil automovil) {
        Result result = serviceAutomovil.Add(automovil);
        return ResponseEntity.ok(result);
    }
    
    @PatchMapping("/{IdAutomovil}")
    public ResponseEntity Update(@RequestBody Automovil automovil, @PathVariable int IdAutomovil) {
        Result result = serviceAutomovil.Update(automovil, IdAutomovil);
        return ResponseEntity.ok(result);
    }
    
    @DeleteMapping("/{IdAutomovil}")
    public ResponseEntity Delete(@PathVariable int IdAutomovil) {
        Result result = serviceAutomovil.Delete(IdAutomovil);
        return ResponseEntity.ok(result);
    }
}
