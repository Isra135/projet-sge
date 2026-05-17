package com.example.sge.controller;

import com.example.sge.model.Note;
import com.example.sge.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.sge.dto.BulletinDTO;
import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    // AJOUTER NOTE
    @PostMapping
    public Note ajouter(@RequestBody Note note) {
        return noteService.ajouter(note);
    }

    // AFFICHER TOUTES LES NOTES
    @GetMapping
    public List<Note> afficherTous() {
        return noteService.afficherTous();
    }

    // NOTES D'UN ETUDIANT
    @GetMapping("/etudiant/{id}")
    public List<Note> notesEtudiant(@PathVariable Long id) {
        return noteService.notesEtudiant(id);
    }

    // NOTES D'UN MODULE
    @GetMapping("/module/{id}")
    public List<Note> notesModule(@PathVariable Long id) {
        return noteService.notesModule(id);
    }

    // MOYENNE D'UN ETUDIANT
    @GetMapping("/moyenne/{id}")
    public Double moyenne(@PathVariable Long id) {
        return noteService.moyenneEtudiant(id);
    }

    // MODIFIER NOTE
    @PutMapping("/{id}")
    public Note modifier(
            @PathVariable Long id,
            @RequestBody Note note
    ) {
        return noteService.modifier(id, note);
    }

    // SUPPRIMER NOTE
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {

        noteService.supprimer(id);
    }
    @GetMapping("/bulletin/{id}")
    public BulletinDTO bulletin(@PathVariable Long id) {
        return noteService.genererBulletin(id);
    }
}