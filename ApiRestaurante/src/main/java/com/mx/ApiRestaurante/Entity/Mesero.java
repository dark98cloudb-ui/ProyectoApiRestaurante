package com.mx.ApiRestaurante.Entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MESERO")
@Data
public class Mesero {
	
	 @Id
	    @Column(name = "ID")
	    private Integer id;

	    @Column(name = "NOMBRE", nullable = false, length = 70)
	    private String nombre;

	    @Column(name = "APP", nullable = false, length = 70)
	    private String app;

	    @Column(name = "APM", length = 70)
	    private String apm;

	    @Column(name = "SUELDO", nullable = false)
	    private BigDecimal sueldo;

	    @OneToMany(mappedBy = "mesero", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	    @JsonIgnore // 👈 oculta las mesas cuando serializas un Mesero
	    private List<Mesas> mesas = new ArrayList<>();

	    // Getters/setters
	    public Integer getId() { return id; }
	    public void setId(Integer id) { this.id = id; }

	    public String getNombre() { return nombre; }
	    public void setNombre(String nombre) { this.nombre = nombre; }

	    public String getApp() { return app; }
	    public void setApp(String app) { this.app = app; }

	    public String getApm() { return apm; }
	    public void setApm(String apm) { this.apm = apm; }

	    public BigDecimal getSueldo() { return sueldo; }
	    public void setSueldo(BigDecimal sueldo) { this.sueldo = sueldo; }

	    public List<Mesas> getMesas() { return mesas; }
	    public void setMesas(List<Mesas> mesas) { this.mesas = mesas; }

}
