package com.example.TP1Springboot.dto;

import lombok.Data;

@Data
public class NoteDTO {
    private Long id;
    private Long idEtudiant;
    private Long idMatiere;
    private double valeur;
    private String type; // DS, EXAMEN, TP
    // remplis seulement en lecture (affichage)
    private String nomEtudiant;
    private String intituleMatiere;
}

