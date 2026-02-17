package com.ginomarin.mesero.DTO;

import lombok.Data;

import java.util.List;

@Data
public class MeseroDTO {
    Long meseroId;
    String name;
    double salario;
    List<Long> comenzales;
}
