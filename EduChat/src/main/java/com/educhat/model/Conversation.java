package com.educhat.model;

import java.sql.Timestamp;
import java.util.List;

public class Conversation {

    private int id;
    private String nom;
    private String type; // "privee", "groupe_classe", "multi_classe", "salle"
    private Timestamp dateCreation;
    private int idCreateur;
    private List<User> participants;

    public Conversation() {}

    public Conversation(int id, String nom, String type, Timestamp dateCreation, int idCreateur, List<User> participants) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.dateCreation = dateCreation;
        this.idCreateur = idCreateur;
        this.participants = participants;
    }

    // Getters
    public int getId()                      { return id; }
    public String getNom()                  { return nom; }
    public String getType()                 { return type; }
    public Timestamp getDateCreation()      { return dateCreation; }
    public int getIdCreateur()              { return idCreateur; }
    public List<User> getParticipants()     { return participants; }

    // Setters
    public void setId(int id)                              { this.id = id; }
    public void setNom(String nom)                         { this.nom = nom; }
    public void setType(String type)                       { this.type = type; }
    public void setDateCreation(Timestamp dateCreation)    { this.dateCreation = dateCreation; }
    public void setIdCreateur(int idCreateur)              { this.idCreateur = idCreateur; }
    public void setParticipants(List<User> participants)   { this.participants = participants; }
}