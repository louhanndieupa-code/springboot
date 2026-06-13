package com.keyce2.demo_sprint.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "recettes")
public class Recette {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double montant;

    @Column(name = "date_versement", nullable = false)
    private LocalDate dateVersement;

    @Column(nullable = false)
    private String statut; // ex: "Validé", "En attente"

    // Relation ManyToOne vers le Taxi
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "taxi_id", nullable = false)
    @JsonBackReference
    private Taxi taxi;

    // Constructeurs
    public Recette() {}

    public Recette(Double montant, LocalDate dateVersement, String statut) {
        this.montant = montant;
        this.dateVersement = dateVersement;
        this.statut = statut;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getMontant() { return montant; }
    public void setMontant(Double montant) { this.montant = montant; }

    public LocalDate getDateVersement() { return dateVersement; }
    public void setDateVersement(LocalDate dateVersement) { this.dateVersement = dateVersement; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Taxi getTaxi() { return taxi; }
    public void setTaxi(Taxi taxi) { this.taxi = taxi; }
}
