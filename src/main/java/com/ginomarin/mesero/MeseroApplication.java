package com.ginomarin.mesero;

import com.ginomarin.mesero.models.*;
import com.ginomarin.mesero.service.ComenzalService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.time.LocalDate;

@SpringBootApplication
@EnableScheduling
public class MeseroApplication {

    public static void main(String[] args) {
        SpringApplication.run(MeseroApplication.class, args);

    }

}
