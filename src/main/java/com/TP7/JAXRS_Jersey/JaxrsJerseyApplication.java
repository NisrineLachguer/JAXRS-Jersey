package com.TP7.JAXRS_Jersey;

import com.TP7.JAXRS_Jersey.entities.Compte;
import com.TP7.JAXRS_Jersey.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class JaxrsJerseyApplication {
    public static void main(String[] args) {
        SpringApplication.run(JaxrsJerseyApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository){
        return args -> {
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), Compte.TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), Compte.TypeCompte.COURANT));
            compteRepository.save(new Compte(null, Math.random()*9000, new Date(), Compte.TypeCompte.EPARGNE));

            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }
}
