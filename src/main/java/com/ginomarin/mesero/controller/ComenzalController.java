package com.ginomarin.mesero.controller;

import com.ginomarin.mesero.DTO.ComenzalDTO;
import com.ginomarin.mesero.models.Comenzal;
import com.ginomarin.mesero.models.Mesero;
import com.ginomarin.mesero.service.ComenzalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StopWatch;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/comenzal")
@Slf4j
public class ComenzalController {

    private final ComenzalService comenzalService;

    public ComenzalController(ComenzalService comenzalService) {
        this.comenzalService = comenzalService;
    }

    @PostMapping()
    public ResponseEntity<ComenzalDTO> guardarComenzal(@RequestBody Comenzal unComenzal){
        return comenzalService.guardarComenzal(unComenzal);
    }

    @GetMapping("/{cedula}")
    public ResponseEntity<ComenzalDTO> buscarComenzalPorCedula(@PathVariable String cedula){
        return comenzalService.findByCedula(cedula);
    }

    @GetMapping("/email")
    public ResponseEntity<ComenzalDTO> buscarPorCorreoDeGmail(@RequestParam String email){
        return comenzalService.findByGoogleEmail(email);
    }

    @PostMapping("/asignar-mesero")
    public ResponseEntity<ComenzalDTO> asignarMesero(@RequestParam long idMesero, @RequestParam long idComenzal){
        return comenzalService.asignarMeseroAComenzal(idMesero, idComenzal);
    }

    @GetMapping("/by-mesero-id")
    public ResponseEntity<List<ComenzalDTO>> buscarComenzalesPorIdDeMesero(@RequestParam Long meseroId){
        return comenzalService.buscarPorMeseroId(meseroId);
    }

    @GetMapping("/between-dates")
    public ResponseEntity<List<ComenzalDTO>> buscarComenzalesEntreFechas(@RequestParam LocalDate after, @RequestParam LocalDate before){
        return comenzalService.findByFechaDeNacimientoBetween(after, before);
    }

    @GetMapping("/unaFuncion")
    public ResponseEntity<String> unaFuncionX(@RequestParam int num){
        StopWatch sw = new StopWatch();
        sw.start();
        ResponseEntity<String> resultado = comenzalService.unaFuncion(num);
        sw.stop();
        log.info("Tiempo de ejecución: " + sw.getTotalTimeMillis() + "ms");
        return resultado;
    }
}



