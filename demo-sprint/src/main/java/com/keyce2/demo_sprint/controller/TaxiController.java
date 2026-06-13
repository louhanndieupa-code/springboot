package com.keyce2.demo_sprint.controller;

import com.keyce2.demo_sprint.model.Taxi;
import com.keyce2.demo_sprint.repository.TaxiRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/taxis")
public class TaxiController {

    private final TaxiRepository taxiRepository;

    public TaxiController(TaxiRepository taxiRepository) {
        this.taxiRepository = taxiRepository;
    }

    @PostMapping
    public ResponseEntity<Taxi> ajouterTaxi(@RequestBody Taxi taxi) {
        Taxi nouveauTaxi = taxiRepository.save(taxi);
        return new ResponseEntity<>(nouveauTaxi, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Taxi>> listerLesTaxis() {
        return ResponseEntity.ok(taxiRepository.findAll());
    }
}
