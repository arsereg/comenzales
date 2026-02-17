package com.ginomarin.mesero.mapper;

import com.ginomarin.mesero.DTO.ComenzalDTO;
import com.ginomarin.mesero.models.Comenzal;
import com.ginomarin.mesero.models.Mesero;
import com.ginomarin.mesero.repository.MeseroRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class ComenzalMapper {

    @Autowired
    MeseroRepository meseroRepository;


    abstract public ComenzalDTO toDto(Comenzal entity);
    abstract public List<ComenzalDTO> toDto(List<Comenzal> entities);
    abstract public Comenzal toEntity(ComenzalDTO dto);
    abstract public List<Comenzal> toEntity(List <ComenzalDTO> dto);

    Mesero map(Long id){
        return meseroRepository.findById(id).orElseThrow();
    }

    Long map(Mesero entity){
        return entity.getMeseroId();
    }


}
