package com.example.TP1Springboot.service;

import com.example.TP1Springboot.dto.MatiereDTO;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService(name = "MatiereService", targetNamespace = "http://scolarite.com/matiere")
public interface MatiereService {
   MatiereDTO getMatieres(@WebParam(name = "id") Long id);
    MatiereDTO ajouterMatiere(@WebParam(name = "matiere") MatiereDTO matiere);
    List<MatiereDTO> listerMatieres();
}
