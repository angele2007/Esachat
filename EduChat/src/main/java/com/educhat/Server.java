package com.educhat;

import com.educhat.handler.AuthHandler;
import com.educhat.handler.MessageHandler;
import com.educhat.handler.FileHandler;
import com.educhat.model.User;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;
import org.json.JSONObject;

import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Server extends WebSocketServer {

    // Map principale : connexion WebSocket → utilisateur connecté
    private Map<WebSocket, User> connectedUsers = new ConcurrentHashMap<>();

    // Les handlers
    private AuthHandler authHandler;
    private MessageHandler messageHandler;
    private FileHandler fileHandler;

    public Server(int port) {
        super(new InetSocketAddress(port));
        this.authHandler    = new AuthHandler(connectedUsers);
        this.messageHandler = new MessageHandler(connectedUsers);
        this.fileHandler    = new FileHandler(connectedUsers);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        System.out.println("Nouvelle connexion : " + conn.getRemoteSocketAddress());
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        System.out.println("Déconnexion : " + conn.getRemoteSocketAddress());
        authHandler.handleDisconnect(conn);
    }

    @Override
    public void onMessage(WebSocket conn, String messageStr) {
        try {
            JSONObject data = new JSONObject(messageStr);
            String type = data.getString("type");

            switch (type) {
                case "AUTH":
                    authHandler.handleAuth(conn, data);
                    break;
                case "MESSAGE":
                    messageHandler.handleMessage(conn, data);
                    break;
                case "LOAD_MESSAGES":
                    messageHandler.handleLoadMessages(conn, data);
                    break;
                case "FILE":
                    fileHandler.handleFile(conn, data);
                    break;
                default:
                    System.out.println("Type inconnu : " + type);
            }

        } catch (Exception e) {
            System.out.println("Erreur message : " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {
        System.out.println("Erreur WebSocket : " + ex.getMessage());
        ex.printStackTrace();
    }

    @Override
    public void onStart() {
        System.out.println("Serveur EduChat démarré sur le port 8080 !");
    }

    public static void main(String[] args) {
        Server server = new Server(8080);
        server.start();
        System.out.println("En attente de connexions...");
    }
}
