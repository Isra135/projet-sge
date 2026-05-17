package com.example.sge.service;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Etudiant;
import com.example.sge.model.Module;
import com.example.sge.model.Note;
import com.example.sge.repository.EtudiantRepository;
import com.example.sge.repository.ModuleRepository;
import com.example.sge.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    // AJOUTER NOTE
    public Note ajouter(Note note) {

        if (note.getValeur() < 0 || note.getValeur() > 20) {
            throw new RuntimeException("La note doit être entre 0 et 20");
        }

        Etudiant etudiant = etudiantRepository
                .findById(note.getEtudiant().getId())
                .orElseThrow(() ->
                        new RuntimeException("Etudiant introuvable"));

        Module module = moduleRepository
                .findById(note.getModule().getId())
                .orElseThrow(() ->
                        new RuntimeException("Module introuvable"));

        note.setEtudiant(etudiant);
        note.setModule(module);

        Note savedNote = noteRepository.save(note);

        mettreAJourMoyenne(etudiant.getId());

        return savedNote;
    }

    // AFFICHER TOUTES LES NOTES
    public List<Note> afficherTous() {
        return noteRepository.findAll();
    }

    // NOTES D'UN ETUDIANT
    public List<Note> notesEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    // NOTES D'UN MODULE
    public List<Note> notesModule(Long moduleId) {
        return noteRepository.findByModuleId(moduleId);
    }

    // MOYENNE ETUDIANT
    public Double moyenneEtudiant(Long etudiantId) {

        Double moyenne =
                noteRepository.calculerMoyennePonderee(etudiantId);

        if (moyenne == null) {
            return 0.0;
        }

        return moyenne;
    }

    // MODIFIER NOTE
    public Note modifier(Long id, Note nouvelleNote) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Note introuvable"));

        if (nouvelleNote.getValeur() < 0
                || nouvelleNote.getValeur() > 20) {

            throw new RuntimeException("La note doit être entre 0 et 20");
        }

        note.setValeur(nouvelleNote.getValeur());

        Note updatedNote = noteRepository.save(note);

        mettreAJourMoyenne(note.getEtudiant().getId());

        return updatedNote;
    }

    // SUPPRIMER NOTE
    public void supprimer(Long id) {

        Note note = noteRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Note introuvable"));

        Long etudiantId = note.getEtudiant().getId();

        noteRepository.delete(note);

        mettreAJourMoyenne(etudiantId);
    }

    // METTRE A JOUR MOYENNE
    public void mettreAJourMoyenne(Long etudiantId) {

        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() ->
                        new RuntimeException("Etudiant introuvable"));

        Double moyenne =
                noteRepository.calculerMoyennePonderee(etudiantId);

        if (moyenne == null) {
            moyenne = 0.0;
        }

        etudiant.setMoyenne(moyenne);

        etudiantRepository.save(etudiant);
    }

    // CALCULER MENTION
    public String calculerMention(Double moyenne) {

        if (moyenne >= 16) {
            return "Très Bien";
        } else if (moyenne >= 14) {
            return "Bien";
        } else if (moyenne >= 12) {
            return "Assez Bien";
        } else if (moyenne >= 10) {
            return "Passable";
        } else {
            return "Ajourné";
        }
    }

    // GENERER BULLETIN
    public BulletinDTO genererBulletin(Long etudiantId) {

        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() ->
                        new RuntimeException("Etudiant introuvable"));

        List<Note> notes =
                noteRepository.findByEtudiantId(etudiantId);

        Double moyenne =
                noteRepository.calculerMoyennePonderee(etudiantId);

        if (moyenne == null) {
            moyenne = 0.0;
        }

        String mention = calculerMention(moyenne);

        boolean admis = moyenne >= 10;

        return new BulletinDTO(
                etudiant,
                notes,
                moyenne,
                mention,
                admis
        );
    }
}