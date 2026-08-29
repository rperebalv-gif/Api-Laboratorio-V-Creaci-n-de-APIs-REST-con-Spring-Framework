package com.example.productos.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.LongAdder;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productos.entities.Productos;

import org.springframework.web.bind.annotation.PutMapping;






@RestController
@RequestMapping("/api/productos")

public class RestProductosController {

    private static final List<Productos> productos = new ArrayList<>();

    static{
       productos.add(new Productos(1548L,"Laptop", 5000.20,"gaming"));
       productos.add(new Productos(4952L,"celular",6000.89,"mobile"));
       productos.add(new Productos(6981L,"PS5",6500.10,"entertaiment"));
       productos.add(new Productos(1600L,"Monitor",2000.10,"add-ons"));



    }
    




    @GetMapping("/")
  
    public String home(){
        return "This is the  start  of the page for the API of  productos";
    }


    @GetMapping
    public  List<Productos> productos(){
        return productos;
    }
    

    //to get the Id  of the product 



    @GetMapping("/{id}")
    public Productos getProductos(@PathVariable Long id){
  return  productos.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }
   
  //Delete  productos



  @DeleteMapping("/{id}")
  public String deleteProductos(@PathVariable Long id){
    Productos encontrado = productos.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    if(encontrado != null){
        productos.remove(encontrado);
        return "Product was deleted  succesfully";
    }else{
        return "Product not found";
    }
  }
      //TODO: process POST request


  @PostMapping
 public String addProductos(@RequestBody Productos producto){
    Long id = productos.stream().mapToLong(Productos::getId).max().orElse(0L)+1;
    producto.setId(id);
    productos.add(producto);
    return "Product was added.";

 }


 @PutMapping("/{id}")
 public String updateProducto(@PathVariable Long id, @RequestBody Productos producto) {
        Productos  productoToUpdate = productos.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    if( productoToUpdate != null){
        productoToUpdate.setNombre(producto.getNombre());
        productoToUpdate.setId(producto.getId());
        productoToUpdate.setPrecio(producto.getPrecio());
        productoToUpdate.setCategoria(producto.getCategoria());

     
     return "Empleado actualizado correctament";
 }else{
    return "Empleado no encontrado";
 }

 }



    
}
