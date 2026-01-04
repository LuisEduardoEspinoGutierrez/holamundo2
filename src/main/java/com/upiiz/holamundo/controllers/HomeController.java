package com.upiiz.holamundo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class HomeController {
    //Controlar en que url se despliegen las paginas
    //http://localhost:8080/   -Mostrar pagina  -GET
    @GetMapping("/")
    public String home(){
        return "index";
    }

    //http://localhost:8080/contacto  -Mostrar pagina de contacto   -GET
    @GetMapping("/contacto")
    public String contacto(){
        return "contacto";
    }

    //http://localhost:8080/galeria  -Mostrar pagina de galeria
    @GetMapping("/galeria")
    public String galeria(){
        return "galeria";
    }

    //http://localhost:8080/nosotros  -Mostrar pagina de nosotros
    @GetMapping("/nosotros")
    public String nosotros(){
        return "nosotros";
    }

}
