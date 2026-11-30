package com.example.TP1Springboot.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Note {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double valeur;
    private String type; // DS, EXAMEN, TP
    @ManyToOne(optional = false)
    private Etudiant etudiant;
    @ManyToOne(optional = false)
    private Matiere matiere;
}
