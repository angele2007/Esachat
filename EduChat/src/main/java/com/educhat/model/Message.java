package com.educhat.model;

import java.sql.Timestamp;

public class Message {

    private int id;
    private String contenu;
    private String typeContenu; // "texte", "image", "fichier"
    private Timestamp dateEnvoi;
    private int idConv;
    private int idExpediteur;

    public Message() {}

    public Message(int id, String contenu, String typeContenu, Timestamp dateEnvoi, int idConv, int idExpediteur) {
        this.id = id;
        this.contenu = contenu;
        this.typeContenu = typeContenu;
        this.dateEnvoi = dateEnvoi;
        this.idConv = idConv;
        this.idExpediteur = idExpediteur;
    }

    // Getters
    public int getId()                 { return id; }
    public String getContenu()         { return contenu; }
    public String getTypeContenu()     { return typeContenu; }
    public Timestamp getDateEnvoi()    { return dateEnvoi; }
    public int getIdConv()             { return idConv; }
    public int getIdExpediteur()       { return idExpediteur; }

    // Setters
    public void setId(int id)                        { this.id = id; }
    public void setContenu(String contenu)           { this.contenu = contenu; }
    public void setTypeContenu(String typeContenu)   { this.typeContenu = typeContenu; }
    public void setDateEnvoi(Timestamp dateEnvoi)    { this.dateEnvoi = dateEnvoi; }
    public void setIdConv(int idConv)                { this.idConv = idConv; }
    public void setIdExpediteur(int idExpediteur)    { this.idExpediteur = idExpediteur; }
}