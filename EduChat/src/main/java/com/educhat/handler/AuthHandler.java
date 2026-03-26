package com.educhat.handler;

import com.educhat.dao.UserDAO;
import com.educhat.model.User;
import org.java_websocket.WebSocket;
import org.json.JSONObject;

import java.sql.SQLException;
import java.util.Map;

public class AuthHandler {

    private UserDAO userDAO = new UserDAO();

    // Map qui associe chaque connexion WebSocket à un utilisateur
    private Map<WebSocket, User> connectedUsers;

    public AuthHandler(Map<WebSocket, User> connectedUsers) {
        this.connectedUsers = connectedUsers;
    }

    public void handleAuth(WebSocket conn, JSONObject data) {
        String email = data.getString("email");
        String codePin = data.getString("codePin");

        try {
            User user = userDAO.findByEmail(email);

            if (user == null) {
                sendError(conn, "Utilisateur introuvable");
                return;
            }

            // Vérification du code PIN
            if (!user.getCodePin().equals(codePin)) {
                sendError(conn, "Code PIN incorrect");
                return;
            }

            // Connexion réussie
            connectedUsers.put(conn, user);
            userDAO.updateStatut(user.getId(), "connecte");

            // Réponse au client
            JSONObject response = new JSONObject();
            response.put("type", "AUTH_SUCCESS");
            response.put("userId", user.getId());
            response.put("nom", user.getNom());
            response.put("prenom", user.getPrenom());
            response.put("role", user.getRole());
            conn.send(response.toString());

        } catch (SQLException e) {
            sendError(conn, "Erreur base de données");
            e.printStackTrace();
        }
    }

    public void handleDisconnect(WebSocket conn) {
        User user = connectedUsers.get(conn);
        if (user != null) {
            try {
                userDAO.updateStatut(user.getId(), "deconnecte");
            } catch (SQLException e) {
                e.printStackTrace();
            }
            connectedUsers.remove(conn);
        }
    }

    private void sendError(WebSocket conn, String message) {
        JSONObject error = new JSONObject();
        error.put("type", "AUTH_ERROR");
        error.put("message", message);
        conn.send(error.toString());
    }
}