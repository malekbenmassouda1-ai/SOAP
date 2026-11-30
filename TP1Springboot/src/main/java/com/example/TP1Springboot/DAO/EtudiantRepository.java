package com.example.TP1Springboot.DAO;


import com.example.TP1Springboot.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    boolean existsByEmail(String email);
    Optional<Etudiant> findByCompteId(Long utilisateurId);
}
