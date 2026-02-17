package com.ginomarin.mesero.service;


import com.ginomarin.mesero.DTO.ComenzalDTO;
import com.ginomarin.mesero.mapper.ComenzalMapper;
import com.ginomarin.mesero.models.Comenzal;
import com.ginomarin.mesero.models.Mesero;
import com.ginomarin.mesero.repository.ComenzalRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Service
public class ComenzalService {

    @Autowired
    private ComenzalRepository comenzalRepository;

    private final MeseroService meseroService;
    private final ComenzalMapper comenzalMapper;


    public ComenzalService(MeseroService meseroService, ComenzalMapper comenzalMapper) {
        this.meseroService = meseroService;
        this.comenzalMapper = comenzalMapper;
    }


    public ResponseEntity<ComenzalDTO> guardarComenzal(Comenzal unComenzal){
        ResponseEntity<ComenzalDTO> resultado;
        if(unComenzal.getFechaDeNacimiento().isBefore(LocalDate.now().minusYears(18))){
            resultado = ResponseEntity.ok(comenzalMapper.toDto(comenzalRepository.save(unComenzal)));
        }else{
            resultado = ResponseEntity.unprocessableContent().build();
        }
        return resultado;
    }

    public ResponseEntity<ComenzalDTO> findByCedula(String cedula) {
        return ResponseEntity.ok(comenzalMapper.toDto(comenzalRepository.findByCedula(cedula)));
    }

    public ResponseEntity<ComenzalDTO> findByGoogleEmail(String email) {
        Optional<Comenzal> resultadoBusqueda = comenzalRepository.findByCorreoContainingIgnoreCase(email);
        ResponseEntity<ComenzalDTO> resultado = ResponseEntity.notFound().build();
        if(resultadoBusqueda.isPresent() && resultadoBusqueda.get().getCorreo().endsWith("gmail.com")){
            resultado = ResponseEntity.ok(comenzalMapper.toDto(resultadoBusqueda.get()));
        }
        return resultado;
    }

    public Comenzal findById(Long id){
        Optional<Comenzal> resultado = comenzalRepository.findById(id);
        return resultado.orElseThrow();
    }

    public ResponseEntity<ComenzalDTO> asignarMeseroAComenzal(long idMesero, long idComenzal){
        Mesero unMesero = meseroService.findById(idMesero);

        Comenzal unComenzal = findById(idComenzal);
        unComenzal.getMeseros().add(unMesero);
        unMesero.getComenzales().add(unComenzal);

        meseroService.guardarMesero(unMesero);
        return ResponseEntity.ok(comenzalMapper.toDto(comenzalRepository.save(unComenzal)));
    }

    public ResponseEntity<List<ComenzalDTO>> buscarPorMeseroId(Long meseroId) {
        return ResponseEntity.ok(comenzalMapper.toDto(comenzalRepository.findByMeseros_MeseroId(meseroId)));
    }

    public ResponseEntity<List<ComenzalDTO>> findByFechaDeNacimientoBetween(LocalDate after, LocalDate before) {
        return ResponseEntity.ok(comenzalMapper.toDto(comenzalRepository.findByFechaDeNacimientoBetween(after, before)));
    }


    public ResponseEntity<String> unaFuncion(int num) {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < num; i++) {
            resultado.append(i);
        }
        return ResponseEntity.ok(resultado.toString());
    }
}

