package com.ginomarin.mesero.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@Entity
@Getter
@Setter
public class Mesero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long meseroId;
    String name;
    double salario;

    @ManyToMany(
            mappedBy = "meseros"
    )
    List<Comenzal> comenzales;

}
