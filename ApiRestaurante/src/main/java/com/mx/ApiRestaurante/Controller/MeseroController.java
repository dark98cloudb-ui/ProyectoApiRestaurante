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

import com.mx.ApiRestaurante.Entity.Mesero;
import com.mx.ApiRestaurante.Service.MeseroService;

@RestController
@RequestMapping("mesero")
public class MeseroController {
	
	@Autowired
    MeseroService service;

    @GetMapping
    public Iterable<Mesero> listar(){
        return service.listar();
    }

    @PostMapping
    public String guardar(@RequestBody Mesero mesero){
        return service.guardar(mesero);
    }

    @GetMapping("{id}")
    public Optional<Mesero> buscar(@PathVariable int id){
        return service.buscar(id);
    }

    @PutMapping
    public String editar(@RequestBody Mesero mesero){
        return service.editar(mesero);
    }

    @DeleteMapping("{id}")
    public String eliminar(@PathVariable int id){
        return service.eliminar(id);
    }

}
