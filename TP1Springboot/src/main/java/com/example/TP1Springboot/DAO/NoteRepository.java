package com.example.TP1Springboot.DAO;



import com.example.TP1Springboot.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByEtudiantId(Long etudiantId);
    List<Note> findByMatiereEnseignantId(Long enseignantId);
    void deleteByEtudiantId(Long etudiantId);
}
