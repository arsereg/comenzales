package com.ginomarin.mesero.repository;

import com.ginomarin.mesero.models.Comenzal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ComenzalRepository extends JpaRepository<Comenzal, Long> {
    Comenzal findByCedula(String cedula);
    Optional<Comenzal> findByCorreoContainingIgnoreCase(String email);

    List<Comenzal> findByMeseros_MeseroId(Long meseroId);

    List<Comenzal> findByFechaDeNacimientoBetween(LocalDate fechaDeNacimientoAfter, LocalDate fechaDeNacimientoBefore);

}
