package com.mx.ApiRestaurante.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.ApiRestaurante.Entity.Mesas;
import com.mx.ApiRestaurante.Entity.Mesero;
import com.mx.ApiRestaurante.Repository.MesasRepository;
import com.mx.ApiRestaurante.Repository.MeseroRepository;

@Service
public class MesasService {

    @Autowired
    MesasRepository repo;

    @Autowired
    MeseroRepository meseroRepo;

    // LISTAR
    public Iterable<Mesas> listar(){
        return repo.findAll();
    }

    // BUSCAR POR ID
    public Optional<Mesas> buscar(int id){
        return repo.findById(id);
    }

    // GUARDAR
    public String guardar(Mesas mesa){

        if(mesa.getId() == 0)
            return "El ID_MESA es obligatorio";

        if(repo.existsById(mesa.getId()))
            return "El ID_MESA ya existe";

        if(mesa.getNumMesa() <= 0)
            return "NUM_MESA debe ser mayor a 0";

        if(mesa.getNumSillas() <= 0)
            return "NUM_SILLAS debe ser mayor a 0";

        if(repo.existsByNumMesa(mesa.getNumMesa()))
            return "NUM_MESA ya existe";

        Optional<Mesero> mesero = meseroRepo.findById(mesa.getIdMesero());

        if(!mesero.isPresent())
            return "El MESERO no existe";

        repo.save(mesa);

        return "Mesa guardada correctamente";
    }

    // EDITAR
    public String editar(Mesas mesa){

        if(!repo.existsById(mesa.getId()))
            return "La mesa no existe";

        if(mesa.getNumMesa() <= 0)
            return "NUM_MESA debe ser mayor a 0";

        if(mesa.getNumSillas() <= 0)
            return "NUM_SILLAS debe ser mayor a 0";

        if(!meseroRepo.existsById(mesa.getIdMesero()))
            return "El MESERO no existe";

        repo.save(mesa);

        return "Mesa editada correctamente";
    }

    // ELIMINAR
    public String eliminar(int id){

        if(!repo.existsById(id))
            return "La mesa no existe";

        repo.deleteById(id);

        return "Mesa eliminada correctamente";
    }
}