package com.ginomarin.mesero.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;




@SpringBootTest
class CalculadoraServiceTest {

    @Autowired
    CalculadoraService calculadoraService;

    @Test
    void sumarDosNumeros_caso_uno() {
        int numeroA = 5;
        int numeroB = 7;
        int resultadoEsperado = 12;
        int resultadoReal = calculadoraService.sumarDosNumeros(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;
    }

    @Test
    void sumarDosNumeros_caso_dos() {

        int numeroA = -5;
        int numeroB = 7;
        int resultadoEsperado = 2;
        int resultadoReal = calculadoraService.sumarDosNumeros(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;


    }

    @Test
    void sumarDosNumeros_caso_tres() {
        int numeroA = 5;
        int numeroB = -7;
        int resultadoEsperado = -2;
        int resultadoReal = calculadoraService.sumarDosNumeros(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;

    }

    @Test
    void sumarDosNumeros_caso_cuatro() {
        int numeroA = -5;
        int numeroB = -7;
        int resultadoEsperado = -12;
        int resultadoReal = calculadoraService.sumarDosNumeros(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;
    }

    @Test
    void sumarDosNumeros_caso_cinco() {
        int numeroA = 2;
        int numeroB = 2;
        int resultadoEsperado = 4;
        int resultadoReal = calculadoraService.sumarDosNumeros(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;
    }

    @Test
    void elevar_caso_uno() {
        int numeroA = 2;
        int numeroB = 2;
        double resultadoEsperado = 4;
        double resultadoReal = calculadoraService.elevar(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;
    }
    @Test
    void elevar_caso_dos() {
        int numeroA = 5;
        int numeroB = 5;
        double resultadoEsperado = 3125;
        double resultadoReal = calculadoraService.elevar(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;
    }
    @Test
    void elevar_caso_tres() {
        int numeroA = 3;
        int numeroB = 5;
        double resultadoEsperado = 243;
        double resultadoReal = calculadoraService.elevar(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;
    }
    @Test
    void elevar_caso_cuatro() {
        int numeroA = 45;
        int numeroB = 3;
        double resultadoEsperado = 91125;
        double resultadoReal = calculadoraService.elevar(numeroA, numeroB);
        assert resultadoEsperado == resultadoReal;
    }




}