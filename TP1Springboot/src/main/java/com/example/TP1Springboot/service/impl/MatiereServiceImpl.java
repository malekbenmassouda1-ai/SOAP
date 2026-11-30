package com.example.TP1Springboot.service.impl;

import com.example.TP1Springboot.DAO.EnseignantRepository;
import com.example.TP1Springboot.DAO.MatiereRepository;
import com.example.TP1Springboot.dto.MatiereDTO;
import com.example.TP1Springboot.service.MatiereService;
import com.example.TP1Springboot.exception.ServiceException;
import com.example.TP1Springboot.model.Enseignant;
import com.example.TP1Springboot.model.Matiere;



import jakarta.jws.WebService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
// MatiereServiceImpl
@WebService(endpointInterface = "com.example.TP1Springboot.service.MatiereService",
        serviceName = "MatiereService", targetNamespace = "http://scolarite.com/matiere")
public class MatiereServiceImpl implements MatiereService {

    private final MatiereRepository repo;
    private final EnseignantRepository enseignantRepo;

    public MatiereServiceImpl(MatiereRepository repo, EnseignantRepository enseignantRepo) {
        this.repo = repo;
        this.enseignantRepo = enseignantRepo;
    }

    @Override
    public MatiereDTO getMatieres(Long id) {
        return toDto(repo.findById(id).orElseThrow(() -> new ServiceException(404, "Matière introuvable")));
    }

    @Override
    public MatiereDTO ajouterMatiere(MatiereDTO dto) {
        if (dto == null || dto.getIntitule() == null || dto.getIntitule().isBlank())
            throw new ServiceException(400, "L'intitulé est obligatoire");
        if (dto.getCoefficient() <= 0)
            throw new ServiceException(400, "Le coefficient doit être strictement positif");
        if (repo.existsByIntituleIgnoreCase(dto.getIntitule().trim()))
            throw new ServiceException(409, "Cette matière existe déjà");

        Matiere m = new Matiere();
        m.setIntitule(dto.getIntitule().trim());
        m.setCoefficient(dto.getCoefficient());
        if (dto.getEnseignantId() != null) {
            Enseignant ens = enseignantRepo.findById(dto.getEnseignantId())
                    .orElseThrow(() -> new ServiceException(404, "Enseignant introuvable"));
            m.setEnseignant(ens);
        }
        return toDto(repo.save(m));
    }

    @Override
    public List<MatiereDTO> listerMatieres() {
        return repo.findAll().stream().map(this::toDto).toList();
    }

    private MatiereDTO toDto(Matiere m) {
        MatiereDTO d = new MatiereDTO();
        d.setId(m.getId());
        d.setIntitule(m.getIntitule());
        d.setCoefficient(m.getCoefficient());

        return d;
    }
}
