package com.educhat.dao;

import com.educhat.config.DBConfig;
import com.educhat.model.Conversation;
import com.educhat.model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConversationDAO {

    // Récupérer toutes les conversations d'un utilisateur
    public List<Conversation> findByUser(int idUser) throws SQLException {
        String sql = "SELECT c.* FROM conversation c " +
                     "JOIN participant p ON c.id_conv = p.id_conv " +
                     "WHERE p.id_user = ? " +
                     "ORDER BY c.date_creation DESC";
        List<Conversation> conversations = new ArrayList<>();
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUser);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Conversation conv = mapConversation(rs);
                conv.setParticipants(findParticipants(conv.getId()));
                conversations.add(conv);
            }
        }
        return conversations;
    }

    // Récupérer une conversation par id
    public Conversation findById(int idConv) throws SQLException {
        String sql = "SELECT * FROM conversation WHERE id_conv = ?";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idConv);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Conversation conv = mapConversation(rs);
                conv.setParticipants(findParticipants(idConv));
                return conv;
            }
        }
        return null;
    }

    // Récupérer les participants d'une conversation
    public List<User> findParticipants(int idConv) throws SQLException {
        String sql = "SELECT u.* FROM utilisateur u " +
                     "JOIN participant p ON u.id_user = p.id_user " +
                     "WHERE p.id_conv = ?";
        List<User> participants = new ArrayList<>();
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idConv);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id_user"));
                user.setNom(rs.getString("nom"));
                user.setPrenom(rs.getString("prenom"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setStatut(rs.getString("statut"));
                participants.add(user);
            }
        }
        return participants;
    }

    // Convertir une ligne SQL en objet Conversation
    private Conversation mapConversation(ResultSet rs) throws SQLException {
        Conversation conv = new Conversation();
        conv.setId(rs.getInt("id_conv"));
        conv.setNom(rs.getString("nom"));
        conv.setType(rs.getString("type"));
        conv.setDateCreation(rs.getTimestamp("date_creation"));
        conv.setIdCreateur(rs.getInt("id_createur"));
        return conv;
    }
}