package com.keyce2.demo_sprint.controller;

import com.keyce2.demo_sprint.model.Recette;
import com.keyce2.demo_sprint.service.RecetteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recettes")
public class RecetteController {

    private final RecetteService recetteService;

    // Injection de dépendance via le constructeur
    public RecetteController(RecetteService recetteService) {
        this.recetteService = recetteService;
    }

    // Endpoint POST /api/recettes?taxiId=X
    @PostMapping
    public ResponseEntity<Recette> ajouterRecette(
            @RequestParam("taxiId") Long taxiId,
            @RequestBody Recette recette) {

        Recette nouvelleRecette = recetteService.creerRecette(taxiId, recette);
        return new ResponseEntity<>(nouvelleRecette, HttpStatus.CREATED);
    }

    // Endpoint GET /api/recettes
    @GetMapping
    public ResponseEntity<List<Recette>> listerLesRecettes() {
        List<Recette> recettes = recetteService.obtenirToutesLesRecettes();
        return ResponseEntity.ok(recettes); // Retourne un code HTTP 200 OK
    }
}
