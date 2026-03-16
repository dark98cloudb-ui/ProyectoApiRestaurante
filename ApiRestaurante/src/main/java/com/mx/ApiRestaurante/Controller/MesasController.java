package com.mx.ApiRestaurante.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestaurante.Entity.Mesas;
import com.mx.ApiRestaurante.Service.MesasService;

@RestController
@RequestMapping("mesas")
public class MesasController {
	
	@Autowired
    MesasService service;

    @GetMapping
    public Iterable<Mesas> listar(){
        return service.listar();
    }

    @PostMapping
    public String guardar(@RequestBody Mesas mesa){
        return service.guardar(mesa);
    }

    @GetMapping("{id}")
    public Optional<Mesas> buscar(@PathVariable int id){
        return service.buscar(id);
    }

    @PutMapping
    public String editar(@RequestBody Mesas mesa){
        return service.editar(mesa);
    }

    @DeleteMapping("{id}")
    public String eliminar(@PathVariable int id){
        return service.eliminar(id);
    }
}
