package com.mx.ApiRestaurante.Repository;

import org.springframework.data.repository.CrudRepository;

import com.mx.ApiRestaurante.Entity.Mesas;

public interface MesasRepository extends CrudRepository<Mesas, Integer>{
	boolean existsByNumMesa(int numMesa);

}
