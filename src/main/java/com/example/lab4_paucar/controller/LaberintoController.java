package com.example.lab4_paucar.controller;

import com.example.lab4_paucar.entity.Casilla;
import com.example.lab4_paucar.repository.CasillaRepository;
import org.springframework.data.geo.Point;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/fostena")
public class LaberintoController {

    final CasillaRepository casillaRepository;
    public LaberintoController(CasillaRepository casillaRepository) {
        this.casillaRepository = casillaRepository;
    }

    @GetMapping
    @RequestMapping("/mapa")
    public String mostrarInit(){

        return "init";
    }




    @PostMapping
    @RequestMapping("/laberinto")
    public String mostrarMapa(@RequestParam(value = "config", required = true) String config, Model model){

        if (config != null && !config.contains("\n\n")) {
            System.out.println("config = \n" + config);
        }

        String[] configArray = config.split("\n\n");

        System.out.println("Laberinto: ");
        System.out.println(configArray[0]);
        System.out.println("Colores: ");
        System.out.println(configArray[1]);


        String[] colorArray = configArray[1].split("\n");
        Map<Character, String> mapaColor = new HashMap<Character, String>();
        for (String color : colorArray) {
            System.out.println(color);
            mapaColor.put(color.charAt(0), color.split(":")[1]);
        }

        String[] filas = configArray[0].split("\n");
       List<Casilla> casillas = new ArrayList<Casilla>();
        int filaCounter = 0;
        for(String fila : filas){
//            System.out.println(fila);
            char[] letras = fila.toCharArray();

            for(int i = 0; i < letras.length; i++){
                Point coordenada = new Point(filaCounter, i);
                Casilla casilla = new Casilla(true, coordenada);
                char letra = letras[i];
                casilla.setColor(mapaColor.get(letra));
                casilla.setEntidad(letra);

                casillas.add(casilla);

            }
            filaCounter++;
        }

        casillaRepository.saveAll(casillas);
        model.addAttribute("casillas", casillas);

        return "laberinto";
    }


}
