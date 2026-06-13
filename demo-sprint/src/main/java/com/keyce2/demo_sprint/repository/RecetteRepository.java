package com.keyce2.demo_sprint.repository;

import com.keyce2.demo_sprint.model.Recette;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecetteRepository extends JpaRepository<Recette, Long> {
    // Hérite de toutes les méthodes CRUD de base
}
