package com.example.TP1Springboot.service.impl;

import com.example.TP1Springboot.dto.UtilisateurDTO;
import com.example.TP1Springboot.exception.ServiceException;
import com.example.TP1Springboot.model.Utilisateur;
import com.example.TP1Springboot.DAO.EtudiantRepository;
import com.example.TP1Springboot.repository.UtilisateurRepository;
import com.example.TP1Springboot.service.AuthService;
import jakarta.jws.WebService;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

@Service
@WebService(endpointInterface = "com.example.TP1Springboot.service.AuthService",
        serviceName = "AuthService", targetNamespace = "http://scolarite.com/auth")
public class AuthServiceImpl implements AuthService {

    private final UtilisateurRepository repo;
    private final EtudiantRepository etudiantRepo;

    public AuthServiceImpl(UtilisateurRepository repo, EtudiantRepository etudiantRepo) {
        this.repo = repo;
        this.etudiantRepo = etudiantRepo;
    }

    @Override
    public UtilisateurDTO authentifier(String login, String motDePasse) {
        if (login == null || login.isBlank() || motDePasse == null || motDePasse.isEmpty())
            throw new ServiceException(400, "Login et mot de passe obligatoires");

        Utilisateur u = repo.findByLogin(login.trim())
                .filter(x -> x.getMotDePasse().equals(hash(motDePasse)))
                .orElseThrow(() -> new ServiceException(401, "Login ou mot de passe incorrect"));

        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setId(u.getId());
        dto.setLogin(u.getLogin());
        dto.setRole(u.getRole());
        if ("ETUDIANT".equals(u.getRole())) {
            etudiantRepo.findByCompteId(u.getId()).ifPresent(e -> dto.setEtudiantId(e.getId()));
        }
        return dto;
    }

    /** Hachage SHA-256 (simple, suffisant pour un mini-projet) */
    public static String hash(String s) {
        try {
            byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(h);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
