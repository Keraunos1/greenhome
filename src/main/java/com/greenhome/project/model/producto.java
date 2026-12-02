package com.greenhome.project.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity 
@Table (name = "producto")
@Data 

public class producto {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_producto")
    private Integer idProducto;
    @Column (name = "nombre")
    private String nombre;
    @Column (name = "descripcion")
    private String descripcion;
    @Column (name = "precio")
    private Double precio;
    @Column (name = "cantidad")
    private Integer cantidad;
    @Column (name = "activo")
    private Boolean activo;
    @Column (name = "id_categoria")
    private Integer idCategoria;
    @Column (name = "id_proveedor")
    private Integer idProveedor;
}
