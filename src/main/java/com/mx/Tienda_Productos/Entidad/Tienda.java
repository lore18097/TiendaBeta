package com.mx.Tienda_Productos.Entidad;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="TIENDA")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tienda {
	@Id
	private int numero;
	private String nombre;
	private String empresa;
	private String ciudad;
	private int codigopostal;
	private String tamano;
	
	@ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	@JoinTable(
	    name = "TIENDA_PRODUCTO",
	    joinColumns = @JoinColumn(name = "NUMERO_TIENDA", referencedColumnName = "NUMERO"),
	    inverseJoinColumns = @JoinColumn(name = "CODIGO_PRODUCTO", referencedColumnName = "CODIGO_BARRAS")
	)
	private List<Producto> productos = new ArrayList<>();

	
}
