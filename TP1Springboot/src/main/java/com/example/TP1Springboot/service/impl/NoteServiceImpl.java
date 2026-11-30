package com.example.TP1Springboot.service.impl;

import com.example.TP1Springboot.dto.MoyenneResultat;
import com.example.TP1Springboot.dto.NoteDTO;
import com.example.TP1Springboot.exception.ServiceException;
import com.example.TP1Springboot.model.Etudiant;
import com.example.TP1Springboot.model.Matiere;
import com.example.TP1Springboot.model.Note;
import com.example.TP1Springboot.DAO.EtudiantRepository;
import com.example.TP1Springboot.DAO.MatiereRepository;
import com.example.TP1Springboot.DAO.NoteRepository;
import com.example.TP1Springboot.service.NoteService;
import jakarta.jws.WebService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@WebService(endpointInterface = "com.example.TP1Springboot.service.NoteService",
        serviceName = "NoteService", targetNamespace = "http://scolarite.com/note")
public class NoteServiceImpl implements NoteService {

    private static final Set<String> TYPES = Set.of("DS", "EXAMEN", "TP");

    private final NoteRepository noteRepo;
    private final EtudiantRepository etudiantRepo;
    private final MatiereRepository matiereRepo;

    public NoteServiceImpl(NoteRepository noteRepo, EtudiantRepository etudiantRepo, MatiereRepository matiereRepo) {
        this.noteRepo = noteRepo;
        this.etudiantRepo = etudiantRepo;
        this.matiereRepo = matiereRepo;
    }

    @Override
    public NoteDTO ajouterNote(NoteDTO dto) {
        if (dto == null || dto.getIdEtudiant() == null || dto.getIdMatiere() == null || dto.getType() == null)
            throw new ServiceException(400, "Étudiant, matière, valeur et type sont obligatoires");
        if (Double.isNaN(dto.getValeur()) || dto.getValeur() < 0 || dto.getValeur() > 20)
            throw new ServiceException(400, "La note doit être comprise entre 0 et 20");
        String type = dto.getType().trim().toUpperCase();
        if (!TYPES.contains(type))
            throw new ServiceException(400, "Le type doit être DS, EXAMEN ou TP");

        Etudiant e = etudiantRepo.findById(dto.getIdEtudiant())
                .orElseThrow(() -> new ServiceException(404, "Étudiant introuvable"));
        Matiere m = matiereRepo.findById(dto.getIdMatiere())
                .orElseThrow(() -> new ServiceException(404, "Matière introuvable"));

        Note n = new Note();
        n.setValeur(dto.getValeur());
        n.setType(type);
        n.setEtudiant(e);
        n.setMatiere(m);
        return toDto(noteRepo.save(n));
    }

    @Override
    public List<NoteDTO> getNotesEtudiant(Long idEtudiant) {
        if (!etudiantRepo.existsById(idEtudiant))
            throw new ServiceException(404, "Étudiant introuvable");
        return noteRepo.findByEtudiantId(idEtudiant).stream().map(this::toDto).toList();
    }

    @Override
    public List<NoteDTO> getNotesEnseignant(Long idEnseignant) {
        if (idEnseignant == null)
            throw new ServiceException(400, "L'identifiant de l'enseignant est obligatoire");
        return noteRepo.findByMatiereEnseignantId(idEnseignant).stream().map(this::toDto).toList();
    }

    @Override
    public MoyenneResultat calculerMoyenne(Long idEtudiant) {
        if (!etudiantRepo.existsById(idEtudiant))
            throw new ServiceException(404, "Étudiant introuvable");
        List<Note> notes = noteRepo.findByEtudiantId(idEtudiant);
        if (notes.isEmpty())
            throw new ServiceException(404, "Aucune note pour cet étudiant");

        // moyenne par matière, puis moyenne pondérée par les coefficients
        Map<Matiere, List<Note>> parMatiere = new HashMap<>();
        for (Note n : notes) parMatiere.computeIfAbsent(n.getMatiere(), k -> new ArrayList<>()).add(n);

        double somme = 0, coefs = 0;
        for (var entry : parMatiere.entrySet()) {
            double moyMatiere = entry.getValue().stream().mapToDouble(Note::getValeur).average().orElse(0);
            somme += moyMatiere * entry.getKey().getCoefficient();
            coefs += entry.getKey().getCoefficient();
        }
        double moyenne = Math.round(somme / coefs * 100.0) / 100.0;

        MoyenneResultat r = new MoyenneResultat();
        r.setIdEtudiant(idEtudiant);
        r.setMoyenne(moyenne);
        r.setMention(mention(moyenne));
        r.setStatut(moyenne >= 10 ? "admis" : "ajourne");
        return r;
    }

    private String mention(double m) {
        if (m >= 16) return "tres bien";
        if (m >= 14) return "bien";
        if (m >= 12) return "assez bien";
        if (m >= 10) return "passable";
        return "aucune";
    }

    private NoteDTO toDto(Note n) {
        NoteDTO d = new NoteDTO();
        d.setId(n.getId());
        d.setIdEtudiant(n.getEtudiant().getId());
        d.setIdMatiere(n.getMatiere().getId());
        d.setValeur(n.getValeur());
        d.setType(n.getType());
        d.setNomEtudiant(n.getEtudiant().getNom() + " " + n.getEtudiant().getPrenom());
        d.setIntituleMatiere(n.getMatiere().getIntitule());
        return d;
    }
}
