package com.example.TP1Springboot.service.impl;


import com.example.TP1Springboot.DAO.EtudiantRepository;
import com.example.TP1Springboot.DAO.NoteRepository;
import com.example.TP1Springboot.service.EtudiantService;
import com.example.TP1Springboot.exception.ServiceException;
import com.example.TP1Springboot.model.Etudiant;
import jakarta.jws.WebService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Service
// EtudiantServiceImpl
@WebService(endpointInterface = "com.example.TP1Springboot.service.EtudiantService",
        serviceName = "EtudiantService", targetNamespace = "http://scolarite.com/etudiant")

public class EtudiantServiceImpl implements EtudiantService {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    private final EtudiantRepository repo;
    private final NoteRepository noteRepo;

    public EtudiantServiceImpl(EtudiantRepository repo, NoteRepository noteRepo) {
        this.repo = repo;
        this.noteRepo = noteRepo;
    }

    @Override
    public Etudiant getEtudiant(Long id) {
        return repo.findById(id).orElseThrow(() -> new ServiceException(404, "Étudiant introuvable"));
    }

    @Override
    public Etudiant ajouterEtudiant(Etudiant e) {
        valider(e);
        if (repo.existsByEmail(e.getEmail()))
            throw new ServiceException(409, "Un étudiant avec cet email existe déjà");
        e.setId(null);
        e.setCompte(null);
        return repo.save(e);
    }

    @Override
    public List<Etudiant> listerEtudiants() {
        return repo.findAll();
    }

    @Override
    public Etudiant modifierEtudiant(Etudiant e) {
        if (e == null || e.getId() == null) throw new ServiceException(400, "L'identifiant est obligatoire");
        Etudiant existant = getEtudiant(e.getId());
        valider(e);
        if (!e.getEmail().equalsIgnoreCase(existant.getEmail()) && repo.existsByEmail(e.getEmail()))
            throw new ServiceException(409, "Un étudiant avec cet email existe déjà");
        existant.setNom(e.getNom());
        existant.setPrenom(e.getPrenom());
        existant.setClasse(e.getClasse());
        existant.setEmail(e.getEmail());
        return repo.save(existant);
    }

    @Override
    @Transactional
    public String supprimerEtudiant(Long id) {
        getEtudiant(id);
        noteRepo.deleteByEtudiantId(id);
        repo.deleteById(id);
        return "Étudiant supprimé";
    }

    private void valider(Etudiant e) {
        if (e == null || vide(e.getNom()) || vide(e.getPrenom()) || vide(e.getClasse()) || vide(e.getEmail()))
            throw new ServiceException(400, "Nom, prénom, classe et email sont obligatoires");
        e.setNom(e.getNom().trim());
        e.setPrenom(e.getPrenom().trim());
        e.setClasse(e.getClasse().trim());
        e.setEmail(e.getEmail().trim());
        if (!EMAIL.matcher(e.getEmail()).matches())
            throw new ServiceException(400, "Format d'email invalide");
    }

    private boolean vide(String s) {
        return s == null || s.isBlank();
    }
}
