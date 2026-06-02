package server;

import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket = new ServerSocket(12345);

            System.out.println("Server started...");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected.");

                ClientHandler clientHandler = new ClientHandler(socket);

                new Thread(clientHandler).start();
            }

        } catch (Exception e) {

            System.out.println("Server error: " + e.getMessage());
        }
    }
}