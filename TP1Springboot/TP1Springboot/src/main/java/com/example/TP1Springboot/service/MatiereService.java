package com.example.TP1Springboot.service;

import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService(name = "MatiereService", targetNamespace = "http://scolarite.com/matiere")
public interface MatiereService {
    com.scolarite.dto.MatiereDTO getMatieres(@WebParam(name = "id") Long id);
    com.scolarite.dto.MatiereDTO ajouterMatiere(@WebParam(name = "matiere") com.scolarite.dto.MatiereDTO matiere);
    List<com.scolarite.dto.MatiereDTO> listerMatieres();
}
