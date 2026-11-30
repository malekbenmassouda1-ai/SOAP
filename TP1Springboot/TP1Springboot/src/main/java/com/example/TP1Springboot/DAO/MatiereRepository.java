package com.example.TP1Springboot.DAO;



import com.example.TP1Springboot.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatiereRepository extends JpaRepository<Matiere, Long> {
    boolean existsByIntituleIgnoreCase(String intitule);
}
