package com.keyce2.demo_sprint.service.impl;

import com.keyce2.demo_sprint.exception.ResourceNotFoundException;
import com.keyce2.demo_sprint.model.Recette;
import com.keyce2.demo_sprint.model.Taxi;
import com.keyce2.demo_sprint.repository.RecetteRepository;
import com.keyce2.demo_sprint.repository.TaxiRepository;
import com.keyce2.demo_sprint.service.RecetteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RecetteServiceImpl implements RecetteService {

    private final RecetteRepository recetteRepository;
    private final TaxiRepository taxiRepository;

    // Injection par constructeur (recommandé)
    public RecetteServiceImpl(RecetteRepository recetteRepository, TaxiRepository taxiRepository) {
        this.recetteRepository = recetteRepository;
        this.taxiRepository = taxiRepository;
    }

    @Override
    @Transactional
    public Recette creerRecette(Long taxiId, Recette recette) {
        // Recherche du taxi, sinon levée de l'exception personnalisée
        Taxi taxi = taxiRepository.findById(taxiId)
                .orElseThrow(() -> new ResourceNotFoundException("Taxi non trouvé avec l'id : " + taxiId));

        // Liaison de la recette au taxi
        recette.setTaxi(taxi);

        // Sauvegarde de la recette
        return recetteRepository.save(recette);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Recette> obtenirToutesLesRecettes() {
        return recetteRepository.findAll();
    }
}
