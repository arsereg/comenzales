package com.ginomarin.mesero.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.Set;

@Data
public class ComenzalDTO {
    Long comenzalId;
    String nombre;
    String cedula;
    LocalDate fechaDeNacimiento;
    String correo;
    Set<Long> meseros;
}
