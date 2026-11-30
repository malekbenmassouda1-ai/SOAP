package com.example.TP1Springboot.service;

import com.example.TP1Springboot.model.Etudiant;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService(name = "EtudiantService", targetNamespace = "http://scolarite.com/etudiant")
public interface EtudiantService {
    Etudiant getEtudiant(@WebParam(name = "id") Long id);
    Etudiant ajouterEtudiant(@WebParam(name = "etudiant") Etudiant etudiant);
    List<Etudiant> listerEtudiants();
    Etudiant modifierEtudiant(@WebParam(name = "etudiant") Etudiant etudiant);
    String supprimerEtudiant(@WebParam(name = "id") Long id);
}
