package com.microservice.ServiceEtudiant.Model;

import lombok.Data;

@Data
public class Etudiant {
    private Integer id;
    private String nom;
    private String email;
    public Etudiant() {}
    public Etudiant(Integer id, String nom, String email) {
        this.id = id; this.nom = nom; this.email = email;
    }
}
