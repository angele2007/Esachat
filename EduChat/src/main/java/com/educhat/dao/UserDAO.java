package com.educhat.dao;

import com.educhat.config.DBConfig;
import com.educhat.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Trouver un utilisateur par email
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE email = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapUser(rs);
            }
        }
        return null;
    }

    // Trouver un utilisateur par id
    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE id_user = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapUser(rs);
            }
        }
        return null;
    }

    // Mettre à jour le statut (connecte/deconnecte)
    public void updateStatut(int id, String statut) throws SQLException {
        String sql = "UPDATE utilisateur SET statut = ? WHERE id_user = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, statut);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }

    // Récupérer tous les utilisateurs
    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM utilisateur";
        List<User> users = new ArrayList<>();
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                users.add(mapUser(rs));
            }
        }
        return users;
    }

    // Convertir une ligne SQL en objet User
    private User mapUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id_user"));
        user.setNom(rs.getString("nom"));
        user.setPrenom(rs.getString("prenom"));
        user.setEmail(rs.getString("email"));
        user.setCodePin(rs.getString("code_pin"));
        user.setPhotoProfil(rs.getString("photo_profil"));
        user.setRole(rs.getString("role"));
        user.setStatut(rs.getString("statut"));
        user.setDateCreation(rs.getTimestamp("date_creation"));
        return user;
    }
}