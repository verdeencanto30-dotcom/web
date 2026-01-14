package com.api_hidroponia.api_hidroponia.controller;
import com.api_hidroponia.api_hidroponia.model.Planta;
import com.api_hidroponia.api_hidroponia.repository.PlantaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
public class PlantaController {
private final PlantaRepository PlantaRepository;


    @PostMapping ("/agregar")
    public String agregarPlanta(@ModelAttribute Planta planta ){
        PlantaRepository.save (planta) ;
        return "redirect:/lista"; 
    }
  @GetMapping("/lista")
public String lista(Model model) {
    model.addAttribute("plantas", PlantaRepository.findAll());
    return "index";
    
}
    @RestController
 public class MiControlador {
    @GetMapping("/inicio")
    public String inicio() {
        return "Bienvenido";
    }
}

@GetMapping("/plantas")
public String plantas(Model model) {
    model.addAttribute("plantas", PlantaRepository.findAll());
    return "index"; // nombre de tu plantilla Thymeleaf
}

@PostMapping("/eliminar/{id}")
public String eliminarPlanta(@PathVariable Long id) {
    PlantaRepository.deleteById(id);
    return "redirect:/plantas"; // vuelve a la lista
}

 public PlantaController ( PlantaRepository plantaRepository){
     this.PlantaRepository = plantaRepository ;
    }

    @GetMapping ("/api_hidroponia")
    public String inicio (Model model ) {
        model.addAttribute ("plantas", PlantaRepository.findAll());
        return "index";
    } 

    @PostMapping("/procesar.php")
    public String postMethodName(@RequestBody String entity) {
     return entity;
    }
     
 }
 

 
