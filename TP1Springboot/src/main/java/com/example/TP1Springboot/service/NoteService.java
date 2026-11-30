package com.example.TP1Springboot.service;

import com.example.TP1Springboot.dto.MoyenneResultat;
import com.example.TP1Springboot.dto.NoteDTO;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService(name = "NoteService", targetNamespace = "http://scolarite.com/note")
public interface NoteService {
    NoteDTO ajouterNote(@WebParam(name = "note") NoteDTO note);
    List<NoteDTO> getNotesEtudiant(@WebParam(name = "idEtudiant") Long idEtudiant);
    List<NoteDTO> getNotesEnseignant(@WebParam(name = "idEnseignant") Long idEnseignant);
    MoyenneResultat calculerMoyenne(@WebParam(name = "idEtudiant") Long idEtudiant);
}
