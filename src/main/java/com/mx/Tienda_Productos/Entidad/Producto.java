package com.mx.Tienda_Productos.Entidad;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="PRODUCTOS2")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

	@Id
	@Column(name="CODIGO_BARRA")
	private String codigoBarras;
	private String nombre;
	private String marca;
	private double precio;
	private int stock;
	private String tipo;
	private int descuento;
	private int estrellas;
	
	@ManyToMany(mappedBy="productos")
	@JsonIgnore
	List<Tienda> tiendas =new ArrayList<>();
}
