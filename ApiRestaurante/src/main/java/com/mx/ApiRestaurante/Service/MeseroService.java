package com.mx.ApiRestaurante.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.ApiRestaurante.Entity.Mesero;
import com.mx.ApiRestaurante.Repository.MeseroRepository;

@Service
public class MeseroService {
	
	@Autowired
    MeseroRepository repo;

    // LISTAR
    public Iterable<Mesero> listar(){
        return repo.findAll();
    }

    // GUARDAR
    public String guardar(Mesero mesero){

        if(repo.existsById(mesero.getId()))
            return "El ID ya existe";

        if(repo.existsByNombreAndAppAndApm(
                mesero.getNombre(),
                mesero.getApp(),
                mesero.getApm()))
            return "El mesero ya existe";

        repo.save(mesero);
        return "Mesero guardado";
    }

    // BUSCAR
    public Optional<Mesero> buscar(int id){
        return repo.findById(id);
    }

    // EDITAR
    public String editar(Mesero mesero){

        if(!repo.existsById(mesero.getId()))
            return "El ID no existe";

        repo.save(mesero);
        return "Mesero editado";
    }

    // ELIMINAR
    public String eliminar(int id){

        if(!repo.existsById(id))
            return "El ID no existe";

        repo.deleteById(id);
        return "Mesero eliminado";
    }

	public Iterable<Mesero> listar1() {
		// TODO Auto-generated method stub
		return null;
	}

}
