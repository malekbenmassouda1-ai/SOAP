package com.example.TP1Springboot.service;

import com.scolarite.dto.MoyenneResultat;
import com.scolarite.dto.NoteDTO;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService(name = "NoteService", targetNamespace = "http://scolarite.com/note")
public interface NoteService {
    NoteDTO ajouterNote(@WebParam(name = "note") NoteDTO note);
    List<NoteDTO> getNotesEtudiant(@WebParam(name = "idEtudiant") Long idEtudiant);
    MoyenneResultat calculerMoyenne(@WebParam(name = "idEtudiant") Long idEtudiant);
}
