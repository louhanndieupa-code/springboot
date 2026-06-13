package com.keyce2.demo_sprint.service;

import com.keyce2.demo_sprint.model.Recette;
import java.util.List;

public interface RecetteService {
    Recette creerRecette(Long taxiId, Recette recette);
    List<Recette> obtenirToutesLesRecettes();
}
