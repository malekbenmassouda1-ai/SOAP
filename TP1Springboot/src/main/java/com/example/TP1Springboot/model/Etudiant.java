package com.example.TP1Springboot.model;

import jakarta.persistence.*;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlTransient;
import lombok.Data;

@Entity
@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class Etudiant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String classe;
    @Column(unique = true)
    private String email;

    // relation COMPTE (0..1) du diagramme de classe
    @OneToOne
    @XmlTransient
    private Utilisateur compte;

    // reçu dans la requête SOAP pour créer le compte, jamais stocké ni renvoyé
    @Transient
    private String motDePasse;
}
