package com.example.TP1Springboot.service;

import com.example.TP1Springboot.dto.UtilisateurDTO;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(name = "AuthService", targetNamespace = "http://scolarite.com/auth")
public interface AuthService {
    UtilisateurDTO authentifier(@WebParam(name = "login") String login,
                                @WebParam(name = "motDePasse") String motDePasse);
}
