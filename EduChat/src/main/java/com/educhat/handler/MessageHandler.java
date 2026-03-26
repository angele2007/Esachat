package com.educhat.handler;

import com.educhat.dao.MessageDAO;
import com.educhat.dao.ConversationDAO;
import com.educhat.model.Message;
import com.educhat.model.User;
import com.educhat.model.Conversation;
import org.java_websocket.WebSocket;
import org.json.JSONObject;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class MessageHandler {

    private MessageDAO messageDAO = new MessageDAO();
    private ConversationDAO conversationDAO = new ConversationDAO();
    private Map<WebSocket, User> connectedUsers;

    public MessageHandler(Map<WebSocket, User> connectedUsers) {
        this.connectedUsers = connectedUsers;
    }

    public void handleMessage(WebSocket conn, JSONObject data) {
        User expediteur = connectedUsers.get(conn);

        if (expediteur == null) {
            sendError(conn, "Non authentifié");
            return;
        }

        try {
            // Créer le message
            Message message = new Message();
            message.setContenu(data.getString("contenu"));
            message.setTypeContenu(data.optString("typeContenu", "texte"));
            message.setIdConv(data.getInt("idConv"));
            message.setIdExpediteur(expediteur.getId());

            // Sauvegarder en base
            message = messageDAO.save(message);

            // Préparer la réponse
            JSONObject response = new JSONObject();
            response.put("type", "NEW_MESSAGE");
            response.put("idMessage", message.getId());
            response.put("contenu", message.getContenu());
            response.put("typeContenu", message.getTypeContenu());
            response.put("idConv", message.getIdConv());
            response.put("idExpediteur", expediteur.getId());
            response.put("nomExpediteur", expediteur.getNom());
            response.put("prenomExpediteur", expediteur.getPrenom());

            // Envoyer à tous les participants connectés
            Conversation conv = conversationDAO.findById(message.getIdConv());
            if (conv != null) {
                broadcastToConversation(conv, response.toString());
            }

        } catch (SQLException e) {
            sendError(conn, "Erreur base de données");
            e.printStackTrace();
        }
    }

    // Charger l'historique d'une conversation
    public void handleLoadMessages(WebSocket conn, JSONObject data) {
        try {
            int idConv = data.getInt("idConv");
            List<Message> messages = messageDAO.findByConversation(idConv);

            JSONObject response = new JSONObject();
            response.put("type", "MESSAGES_HISTORY");
            response.put("idConv", idConv);

            org.json.JSONArray messagesArray = new org.json.JSONArray();
            for (Message msg : messages) {
                JSONObject m = new JSONObject();
                m.put("idMessage", msg.getId());
                m.put("contenu", msg.getContenu());
                m.put("typeContenu", msg.getTypeContenu());
                m.put("dateEnvoi", msg.getDateEnvoi().toString());
                m.put("idExpediteur", msg.getIdExpediteur());
                messagesArray.put(m);
            }
            response.put("messages", messagesArray);
            conn.send(response.toString());

        } catch (SQLException e) {
            sendError(conn, "Erreur base de données");
            e.printStackTrace();
        }
    }

    // Envoyer un message à tous les participants connectés
    private void broadcastToConversation(Conversation conv, String message) {
        List<User> participants = conv.getParticipants();
        for (Map.Entry<WebSocket, User> entry : connectedUsers.entrySet()) {
            for (User participant : participants) {
                if (participant.getId() == entry.getValue().getId()) {
                    entry.getKey().send(message);
                    break;
                }
            }
        }
    }

    private void sendError(WebSocket conn, String message) {
        JSONObject error = new JSONObject();
        error.put("type", "MESSAGE_ERROR");
        error.put("message", message);
        conn.send(error.toString());
    }
}