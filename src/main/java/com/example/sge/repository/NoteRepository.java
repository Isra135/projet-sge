package com.example.sge.repository;

import com.example.sge.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByEtudiantId(Long etudiantId);

    List<Note> findByModuleId(Long moduleId);

    // MOYENNE SIMPLE
    @Query("""
            SELECT AVG(n.valeur)
            FROM Note n
            WHERE n.etudiant.id = :etudiantId
            """)
    Double calculerMoyenne(Long etudiantId);

    // MOYENNE PONDEREE
    @Query("""
            SELECT
            SUM(n.valeur * n.module.coefficient)
            /
            SUM(n.module.coefficient)

            FROM Note n

            WHERE n.etudiant.id = :etudiantId
            """)
    Double calculerMoyennePonderee(Long etudiantId);

}