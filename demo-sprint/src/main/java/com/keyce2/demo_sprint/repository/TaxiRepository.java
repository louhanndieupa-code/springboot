package com.keyce2.demo_sprint.repository;

import com.keyce2.demo_sprint.model.Taxi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TaxiRepository extends JpaRepository<Taxi, Long> {
    // Méthode dérivée (Query Method) pour trouver un taxi par sa plaque
    Optional<Taxi> findByPlaqueImmatriculation(String plaqueImmatriculation);
}
