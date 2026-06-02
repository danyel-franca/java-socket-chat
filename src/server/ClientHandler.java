package server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader entrada;
    private PrintWriter saida;

    private String nickname;

    private static ArrayList<ClientHandler> clientes = new ArrayList<>();

    public ClientHandler(Socket socket) {

        try {

            this.socket = socket;

            entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            saida = new PrintWriter(
                    socket.getOutputStream(),
                    true);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void run() {

        try {

            nickname = entrada.readLine();

            clientes.add(this);

            enviarParaTodos(
                    nickname + " joined the chat.");

            String mensagem;

            while ((mensagem = entrada.readLine()) != null) {

                enviarParaTodos(
                        nickname + ": " + mensagem);
            }

        } catch (Exception e) {

            System.out.println(
                    nickname + " disconnected.");

        } finally {

            clientes.remove(this);

            enviarParaTodos(
                    nickname + " left the chat.");

            try {

                socket.close();

            } catch (Exception ignored) {
            }
        }
    }

    private void enviarParaTodos(String mensagem) {

        for (ClientHandler cliente : clientes) {

            cliente.saida.println(mensagem);
        }
    }
}