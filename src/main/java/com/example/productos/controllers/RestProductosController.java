package com.example.productos.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class RestProductosController {


    @GetMapping("/")
  
    public String home(){
        return "This is the  start  of the page for the API of  productos";
    }
}
