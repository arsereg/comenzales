package com.ginomarin.mesero.repository;

import com.ginomarin.mesero.models.Mesero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeseroRepository extends JpaRepository<Mesero, Long> {
}
