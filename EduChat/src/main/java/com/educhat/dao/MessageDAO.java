package com.educhat.dao;

import com.educhat.config.DBConfig;
import com.educhat.model.Message;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    // Sauvegarder un nouveau message
    public Message save(Message message) throws SQLException {
        String sql = "INSERT INTO message (contenu, type_contenu, id_conv, id_expediteur) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, message.getContenu());
            stmt.setString(2, message.getTypeContenu());
            stmt.setInt(3, message.getIdConv());
            stmt.setInt(4, message.getIdExpediteur());
            stmt.executeUpdate();

            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                message.setId(keys.getInt(1));
            }
        }
        return message;
    }

    // Récupérer tous les messages d'une conversation
    public List<Message> findByConversation(int idConv) throws SQLException {
        String sql = "SELECT * FROM message WHERE id_conv = ? ORDER BY date_envoi ASC";
        List<Message> messages = new ArrayList<>();
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idConv);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                messages.add(mapMessage(rs));
            }
        }
        return messages;
    }

    // Récupérer les derniers messages d'une conversation
    public List<Message> findLastMessages(int idConv, int limite) throws SQLException {
        String sql = "SELECT * FROM message WHERE id_conv = ? ORDER BY date_envoi DESC LIMIT ?";
        List<Message> messages = new ArrayList<>();
        try (Connection conn = DBConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idConv);
            stmt.setInt(2, limite);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                messages.add(mapMessage(rs));
            }
        }
        return messages;
    }

    // Convertir une ligne SQL en objet Message
    private Message mapMessage(ResultSet rs) throws SQLException {
        Message message = new Message();
        message.setId(rs.getInt("id_message"));
        message.setContenu(rs.getString("contenu"));
        message.setTypeContenu(rs.getString("type_contenu"));
        message.setDateEnvoi(rs.getTimestamp("date_envoi"));
        message.setIdConv(rs.getInt("id_conv"));
        message.setIdExpediteur(rs.getInt("id_expediteur"));
        return message;
    }
}