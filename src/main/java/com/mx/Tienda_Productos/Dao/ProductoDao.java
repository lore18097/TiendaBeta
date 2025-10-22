package com.mx.Tienda_Productos.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Tienda_Productos.Entidad.Producto;

public interface ProductoDao extends JpaRepository<Producto,String>{

}
