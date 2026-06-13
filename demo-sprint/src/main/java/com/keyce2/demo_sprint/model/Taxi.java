package com.keyce2.demo_sprint.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "taxis")
public class Taxi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "num_chassis", unique = true, nullable = false)
    private String numeroChassis;

    @Column(name = "plaque_immatriculation", unique = true, nullable = false)
    private String plaqueImmatriculation;

    @Column(name = "chauffeur_principal", nullable = false)
    private String chauffeurPrincipal;

    // Relation bidirectionnelle : Un taxi a plusieurs recettes.
    @OneToMany(mappedBy = "taxi", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Recette> recettes = new ArrayList<>();

    // Constructeurs
    public Taxi() {}

    public Taxi(String numeroChassis, String plaqueImmatriculation, String chauffeurPrincipal) {
        this.numeroChassis = numeroChassis;
        this.plaqueImmatriculation = plaqueImmatriculation;
        this.chauffeurPrincipal = chauffeurPrincipal;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroChassis() { return numeroChassis; }
    public void setNumeroChassis(String numeroChassis) { this.numeroChassis = numeroChassis; }

    public String getPlaqueImmatriculation() { return plaqueImmatriculation; }
    public void setPlaqueImmatriculation(String plaqueImmatriculation) { this.plaqueImmatriculation = plaqueImmatriculation; }

    public String getChauffeurPrincipal() { return chauffeurPrincipal; }
    public void setChauffeurPrincipal(String chauffeurPrincipal) { this.chauffeurPrincipal = chauffeurPrincipal; }

    public List<Recette> getRecettes() { return recettes; }
    public void setRecettes(List<Recette> recettes) { this.recettes = recettes; }
}
