package com.example.TP1Springboot.service.impl;

import com.example.TP1Springboot.exception.ServiceException;
import com.example.TP1Springboot.model.Etudiant;
import com.example.TP1Springboot.model.Utilisateur;
import com.example.TP1Springboot.DAO.EtudiantRepository;
import com.example.TP1Springboot.DAO.NoteRepository;
import com.example.TP1Springboot.repository.UtilisateurRepository;
import com.example.TP1Springboot.service.AuthService;
import com.example.TP1Springboot.service.EtudiantService;
import jakarta.jws.WebService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Service
@WebService(endpointInterface = "com.example.TP1Springboot.service.EtudiantService",
        serviceName = "EtudiantService", targetNamespace = "http://scolarite.com/etudiant")
public class EtudiantServiceImpl implements EtudiantService {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final String MDP_PAR_DEFAUT = "etudiant123";

    private final EtudiantRepository repo;
    private final NoteRepository noteRepo;
    private final UtilisateurRepository utilisateurRepo;

    public EtudiantServiceImpl(EtudiantRepository repo, NoteRepository noteRepo, UtilisateurRepository utilisateurRepo) {
        this.repo = repo;
        this.noteRepo = noteRepo;
        this.utilisateurRepo = utilisateurRepo;
    }

    @Override
    public Etudiant getEtudiant(Long id) {
        return repo.findById(id).orElseThrow(() -> new ServiceException(404, "Étudiant introuvable"));
    }

    @Override
    @Transactional
    public Etudiant ajouterEtudiant(Etudiant e) {
        valider(e);
        if (repo.existsByEmail(e.getEmail()))
            throw new ServiceException(409, "Un étudiant avec cet email existe déjà");
        String mdp = e.getMotDePasse();
        e.setId(null);
        e.setMotDePasse(null);
        // le compte de connexion : login = email, rôle ETUDIANT
        e.setCompte(creerCompte(e.getEmail(), mdp == null || mdp.isBlank() ? MDP_PAR_DEFAUT : mdp));
        return repo.save(e);
    }

    @Override
    public List<Etudiant> listerEtudiants() {
        return repo.findAll();
    }

    @Override
    @Transactional
    public Etudiant modifierEtudiant(Etudiant e) {
        if (e == null || e.getId() == null) throw new ServiceException(400, "L'identifiant est obligatoire");
        Etudiant existant = getEtudiant(e.getId());
        valider(e);
        if (!e.getEmail().equalsIgnoreCase(existant.getEmail()) && repo.existsByEmail(e.getEmail()))
            throw new ServiceException(409, "Un étudiant avec cet email existe déjà");

        String mdp = e.getMotDePasse();
        Utilisateur compte = existant.getCompte();
        if (compte == null) {
            if (mdp != null && !mdp.isBlank()) existant.setCompte(creerCompte(e.getEmail(), mdp));
        } else {
            if (!compte.getLogin().equals(e.getEmail())) {
                verifierLoginLibre(e.getEmail());
                compte.setLogin(e.getEmail());
            }
            if (mdp != null && !mdp.isBlank()) compte.setMotDePasse(AuthServiceImpl.hash(mdp));
            utilisateurRepo.save(compte);
        }

        existant.setNom(e.getNom());
        existant.setPrenom(e.getPrenom());
        existant.setClasse(e.getClasse());
        existant.setEmail(e.getEmail());
        return repo.save(existant);
    }

    @Override
    @Transactional
    public String supprimerEtudiant(Long id) {
        Etudiant e = getEtudiant(id);
        noteRepo.deleteByEtudiantId(id);
        repo.delete(e);
        if (e.getCompte() != null) utilisateurRepo.delete(e.getCompte());
        return "Étudiant supprimé";
    }

    private Utilisateur creerCompte(String login, String motDePasse) {
        verifierLoginLibre(login);
        Utilisateur u = new Utilisateur();
        u.setLogin(login);
        u.setMotDePasse(AuthServiceImpl.hash(motDePasse));
        u.setRole("ETUDIANT");
        return utilisateurRepo.save(u);
    }

    private void verifierLoginLibre(String login) {
        if (utilisateurRepo.findByLogin(login).isPresent())
            throw new ServiceException(409, "Un compte avec ce login existe déjà");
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
