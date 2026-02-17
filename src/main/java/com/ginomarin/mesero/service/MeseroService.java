package com.ginomarin.mesero.service;



import com.ginomarin.mesero.DTO.MeseroDTO;
import com.ginomarin.mesero.mapper.MeseroMapper;
import com.ginomarin.mesero.models.Mesero;

import com.ginomarin.mesero.repository.MeseroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;



@Service
public class MeseroService {

    private final MeseroRepository meseroRepository;

    private final MeseroMapper meseroMapper;


    public MeseroService(MeseroRepository meseroRepository, MeseroMapper meseroMapper) {
        this.meseroRepository = meseroRepository;
        this.meseroMapper = meseroMapper;
    }

    public ResponseEntity<MeseroDTO> guardarMesero(Mesero unMesero){
        return ResponseEntity.ok(meseroMapper.toDTO(meseroRepository.save(unMesero)));
    }

    public Mesero findById(long id){
        return meseroRepository.findById(id).orElseThrow();
    }





}
