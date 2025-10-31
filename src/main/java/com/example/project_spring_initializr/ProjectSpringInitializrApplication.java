package com.example.project_spring_initializr;

import com.example.project_spring_initializr.entities.Compte;
import com.example.project_spring_initializr.entities.TypeCompte;
import com.example.project_spring_initializr.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class ProjectSpringInitializrApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectSpringInitializrApplication.class, args);
    }

    // Bean pour l'initialisation des données au démarrage
    @Bean
    CommandLineRunner start(CompteRepository compteRepository){
        return args -> {
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), TypeCompte.EPARGNE));

            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }
}