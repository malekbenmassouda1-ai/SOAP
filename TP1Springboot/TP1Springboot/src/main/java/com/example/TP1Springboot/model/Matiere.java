package com.example.TP1Springboot.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Matiere {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String intitule;
    private double coefficient;
    @ManyToOne
    private Enseignant enseignant;
}
