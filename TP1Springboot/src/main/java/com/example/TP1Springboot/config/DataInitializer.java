package com.example.TP1Springboot.config;


import com.example.TP1Springboot.model.Administrateur;
import com.example.TP1Springboot.model.Enseignant;

import com.example.TP1Springboot.service.impl.AuthServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Crée des comptes de test au premier démarrage. */
@Component
public class DataInitializer implements CommandLineRunner {

    private final com.example.TP1Springboot.repository.UtilisateurRepository repo;

    public DataInitializer(com.example.TP1Springboot.repository.UtilisateurRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.findByLogin("admin").isEmpty()) {
            Administrateur a = new Administrateur();
            a.setLogin("admin");
            a.setMotDePasse(AuthServiceImpl.hash("admin123"));
            a.setRole("ADMIN");
            repo.save(a);
        }
        if (repo.findByLogin("prof").isEmpty()) {
            Enseignant e = new Enseignant();
            e.setLogin("prof");
            e.setMotDePasse(AuthServiceImpl.hash("prof123"));
            e.setRole("ENSEIGNANT");
            repo.save(e);
        }
    }
}
