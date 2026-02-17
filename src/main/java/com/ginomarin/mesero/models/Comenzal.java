package com.ginomarin.mesero.models;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Set;

@NoArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "comenzales",
    indexes = {
        @Index(name = "idx_cedula", columnList = "cedula")
    }
)
public class Comenzal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long comenzalId;
    String nombre;
    @Column(name = "cedula", unique = true, nullable = false)
    String cedula;
    LocalDate fechaDeNacimiento;
    String correo;

    @ManyToMany
    @JoinTable(
            name = "sirve_a",
            joinColumns = @JoinColumn(name = "comenzalId"),
            inverseJoinColumns = @JoinColumn(name = "meseroId")
    )
    Set<Mesero> meseros;
}
