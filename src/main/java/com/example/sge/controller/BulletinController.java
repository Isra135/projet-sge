package com.example.sge.controller;

import com.example.sge.dto.BulletinDTO;
import com.example.sge.model.Etudiant;
import com.example.sge.repository.EtudiantRepository;
import com.example.sge.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bulletins")
public class BulletinController {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private NoteService noteService;

    // LISTE DES BULLETINS
    @GetMapping
    public String listeBulletins(Model model) {

        List<Etudiant> etudiants = etudiantRepository.findAll();

        List<BulletinDTO> bulletins = new ArrayList<>();

        for (Etudiant etudiant : etudiants) {

            BulletinDTO bulletin =
                    noteService.genererBulletin(etudiant.getId());

            bulletins.add(bulletin);
        }

        model.addAttribute("bulletins", bulletins);

        return "bulletins/liste";
    }

    // DETAIL D'UN BULLETIN
    @GetMapping("/{etudiantId}")
    public String detailBulletin(
            @PathVariable Long etudiantId,
            Model model
    ) {

        BulletinDTO bulletin =
                noteService.genererBulletin(etudiantId);

        model.addAttribute("bulletin", bulletin);

        return "bulletins/detail";
    }
}