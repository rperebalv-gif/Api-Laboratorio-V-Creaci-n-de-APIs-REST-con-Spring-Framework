package com.example.productos.entities;

public class Productos {
    private  Long id;
    private  String name;
    private  Double  price;
    private String categoria;

    public Productos(){
    }
        public Productos(Long id, String name, Double   price, String categoria){
            this.id = id;
            this.name = name;
            this.price = price;
            this.categoria = categoria;
        }
     
    public Long getId() 
    { return id; }

    public void setId(Long id)
     { this.id = id; }

    public String getNombre()
     { return name; }

    public void setNombre(String name)
     { this.name =  name; }

    public Double getPrecio() 
    { return price; }

    public void setPrecio(Double price) 
    { this.price = price; }

    public String getCategoria()
     { return categoria; }

    public void setCategoria(String categoria)
     { this.categoria = categoria; }

}
