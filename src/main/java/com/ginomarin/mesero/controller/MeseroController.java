package com.ginomarin.mesero.controller;

import com.ginomarin.mesero.DTO.MeseroDTO;
import com.ginomarin.mesero.models.Mesero;
import com.ginomarin.mesero.service.MeseroService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mesero")
@Slf4j
public class MeseroController {


    private final MeseroService meseroService;

    public MeseroController(MeseroService meseroService) {
        this.meseroService = meseroService;
    }


    @PostMapping
    public ResponseEntity<MeseroDTO> guardarMesero(@RequestBody Mesero unMesero){
        return meseroService.guardarMesero(unMesero);
    }

}
