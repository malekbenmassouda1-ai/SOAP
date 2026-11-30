package com.example.TP1Springboot.DAO;


import com.example.TP1Springboot.model.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
}
