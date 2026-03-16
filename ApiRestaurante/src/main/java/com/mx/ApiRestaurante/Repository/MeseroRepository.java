package com.mx.ApiRestaurante.Repository;

import org.springframework.data.repository.CrudRepository;
import com.mx.ApiRestaurante.Entity.Mesero;

public interface MeseroRepository extends CrudRepository<Mesero, Integer>{

	boolean existsByNombreAndAppAndApm(String nombre, String app, String apm);

}
