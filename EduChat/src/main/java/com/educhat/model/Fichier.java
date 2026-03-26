package com.educhat.model;

public class Fichier {

    private int id;
    private String nomOriginal;
    private String cheminServeur;
    private String typeMime;
    private long tailleOctets;
    private int idMessage;

    public Fichier() {}

    public Fichier(int id, String nomOriginal, String cheminServeur, String typeMime, long tailleOctets, int idMessage) {
        this.id = id;
        this.nomOriginal = nomOriginal;
        this.cheminServeur = cheminServeur;
        this.typeMime = typeMime;
        this.tailleOctets = tailleOctets;
        this.idMessage = idMessage;
    }

    // Getters
    public int getId()                  { return id; }
    public String getNomOriginal()      { return nomOriginal; }
    public String getCheminServeur()    { return cheminServeur; }
    public String getTypeMime()         { return typeMime; }
    public long getTailleOctets()       { return tailleOctets; }
    public int getIdMessage()           { return idMessage; }

    // Setters
    public void setId(int id)                          { this.id = id; }
    public void setNomOriginal(String nomOriginal)     { this.nomOriginal = nomOriginal; }
    public void setCheminServeur(String cheminServeur) { this.cheminServeur = cheminServeur; }
    public void setTypeMime(String typeMime)           { this.typeMime = typeMime; }
    public void setTailleOctets(long tailleOctets)     { this.tailleOctets = tailleOctets; }
    public void setIdMessage(int idMessage)            { this.idMessage = idMessage; }
}