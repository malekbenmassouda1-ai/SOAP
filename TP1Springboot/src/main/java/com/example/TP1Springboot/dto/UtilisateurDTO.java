package com.example.TP1Springboot.dto;


import lombok.Data;

@Data
public class UtilisateurDTO {
    private Long id;
    private String login;
    private String role;       // ADMIN, ENSEIGNANT, ETUDIANT
    private Long etudiantId;   // renseigné si le compte est celui d'un étudiant
}
