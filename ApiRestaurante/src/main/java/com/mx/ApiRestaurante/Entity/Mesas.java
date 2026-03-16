package com.mx.ApiRestaurante.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MESAS")
@Data
public class Mesas {
	
	@Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NUM_MESA", nullable = false)
    private Integer numMesa;

    @Column(name = "NUM_SILLAS", nullable = false)
    private Integer numSillas;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "ID_MESERO", nullable = false)
    @JsonIgnoreProperties({"app", "apm", "sueldo", "mesas"}) // solo se verán id y nombre del mesero
    private Mesero mesero;

    // Getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getNumMesa() { return numMesa; }
    public void setNumMesa(Integer numMesa) { this.numMesa = numMesa; }

    public Integer getNumSillas() { return numSillas; }
    public void setNumSillas(Integer numSillas) { this.numSillas = numSillas; }

    public Mesero getMesero() { return mesero; }
    public void setMesero(Mesero mesero) { this.mesero = mesero; }
	public Integer getIdMesero() {
		// TODO Auto-generated method stub
		return null;
	}

}
