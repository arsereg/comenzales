package com.ginomarin.mesero.mapper;

import com.ginomarin.mesero.DTO.MeseroDTO;
import com.ginomarin.mesero.models.Comenzal;
import com.ginomarin.mesero.models.Mesero;
import com.ginomarin.mesero.repository.ComenzalRepository;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


@Mapper(componentModel = "spring")
public abstract class MeseroMapper {

    @Autowired
    ComenzalRepository comenzalRepository;


    abstract public MeseroDTO toDTO(Mesero entity);
    abstract public List<MeseroDTO> toDTO(List<Mesero> entity);
    abstract public Mesero toEntity(MeseroDTO entity);
    abstract public List<Mesero> toEntity(List<MeseroDTO> entity);

    Long map(Comenzal comenzal){
        return comenzal.getComenzalId();
    }

    Comenzal map(Long id){
        return comenzalRepository.findById(id).orElseThrow();
    }
}
