package com.educhat.handler;

import com.educhat.dao.MessageDAO;
import com.educhat.model.Fichier;
import com.educhat.model.Message;
import com.educhat.model.User;
import org.java_websocket.WebSocket;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;

public class FileHandler {

    private MessageDAO messageDAO = new MessageDAO();
    private Map<WebSocket, User> connectedUsers;

    // Dossier où les fichiers seront sauvegardés
    private static final String UPLOAD_DIR = "C:/wamp64/www/ESAchat/uploads/";

    public FileHandler(Map<WebSocket, User> connectedUsers) {
        this.connectedUsers = connectedUsers;
        // Créer le dossier uploads s'il n'existe pas
        new File(UPLOAD_DIR).mkdirs();
    }

    public void handleFile(WebSocket conn, JSONObject data) {
        User expediteur = connectedUsers.get(conn);

        if (expediteur == null) {
            sendError(conn, "Non authentifié");
            return;
        }

        try {
            String nomOriginal = data.getString("nomFichier");
            String base64Data  = data.getString("data");
            int idConv         = data.getInt("idConv");
            String typeMime    = data.optString("typeMime", "application/octet-stream");

            // Décoder le base64
            byte[] fileBytes = Base64.getDecoder().decode(base64Data);

            // Générer un nom unique pour éviter les conflits
            String extension  = nomOriginal.contains(".") ? nomOriginal.substring(nomOriginal.lastIndexOf(".")) : "";
            String nomUnique  = UUID.randomUUID().toString() + extension;
            String chemin     = UPLOAD_DIR + nomUnique;

            // Sauvegarder le fichier sur le disque
            try (FileOutputStream fos = new FileOutputStream(chemin)) {
                fos.write(fileBytes);
            }

            // Créer le message associé
            Message message = new Message();
            message.setContenu(nomOriginal);
            message.setTypeContenu("fichier");
            message.setIdConv(idConv);
            message.setIdExpediteur(expediteur.getId());
            message = messageDAO.save(message);

            // Réponse au client avec l'URL du fichier
            JSONObject response = new JSONObject();
            response.put("type", "NEW_FILE");
            response.put("idMessage", message.getId());
            response.put("nomFichier", nomOriginal);
            response.put("urlFichier", "http://localhost/ESAchat/uploads/" + nomUnique);
            response.put("typeMime", typeMime);
            response.put("idConv", idConv);
            response.put("idExpediteur", expediteur.getId());
            response.put("nomExpediteur", expediteur.getNom());
            response.put("prenomExpediteur", expediteur.getPrenom());
            conn.send(response.toString());

        } catch (SQLException e) {
            sendError(conn, "Erreur base de données");
            e.printStackTrace();
        } catch (IOException e) {
            sendError(conn, "Erreur sauvegarde fichier");
            e.printStackTrace();
        }
    }

    private void sendError(WebSocket conn, String message) {
        JSONObject error = new JSONObject();
        error.put("type", "FILE_ERROR");
        error.put("message", message);
        conn.send(error.toString());
    }
}