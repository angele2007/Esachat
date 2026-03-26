package com.educhat.model;

import java.sql.Timestamp;

public class User {

    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String codePin;
    private String photoProfil;
    private String role; // "eleve", "enseignant", "admin"
    private String statut; // "connecte", "deconnecte"
    private Timestamp dateCreation;

    public User() {}

    public User(int id, String nom, String prenom, String email, String codePin, String photoProfil, String role, String statut, Timestamp dateCreation) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.codePin = codePin;
        this.photoProfil = photoProfil;
        this.role = role;
        this.statut = statut;
        this.dateCreation = dateCreation;
    }

    // Getters
    public int getId()                  { return id; }
    public String getNom()              { return nom; }
    public String getPrenom()           { return prenom; }
    public String getEmail()            { return email; }
    public String getCodePin()          { return codePin; }
    public String getPhotoProfil()      { return photoProfil; }
    public String getRole()             { return role; }
    public String getStatut()           { return statut; }
    public Timestamp getDateCreation()  { return dateCreation; }

    // Setters
    public void setId(int id)                         { this.id = id; }
    public void setNom(String nom)                    { this.nom = nom; }
    public void setPrenom(String prenom)              { this.prenom = prenom; }
    public void setEmail(String email)                { this.email = email; }
    public void setCodePin(String codePin)            { this.codePin = codePin; }
    public void setPhotoProfil(String photoProfil)    { this.photoProfil = photoProfil; }
    public void setRole(String role)                  { this.role = role; }
    public void setStatut(String statut)              { this.statut = statut; }
    public void setDateCreation(Timestamp dateCreation){ this.dateCreation = dateCreation; }
}