package com.example.TP1Springboot.dto;

import lombok.Data;

@Data
public class MoyenneResultat {
    private Long idEtudiant;
    private double moyenne;
    private String mention; // passable, assez bien, bien, tres bien (ou "aucune")
    private String statut;  // admis / ajourne
}
