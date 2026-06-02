    package client;

    import java.io.BufferedReader;
    import java.io.InputStreamReader;
    import java.io.PrintWriter;
    import java.net.Socket;
    import java.util.Scanner;

    public class ChatClient {

    public static void main(String[] args) {

        try {

            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter your nickname: ");
            String nickname = scanner.nextLine();

            Socket socket = new Socket("localhost", 12345);

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter saida = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            saida.println(nickname);

            System.out.println("Connected to chat!");

            Thread receberMensagens = new Thread(() -> {

                try {

                    String mensagem;

                    while ((mensagem = entrada.readLine()) != null) {

                        System.out.println(mensagem);
                    }

                } catch (Exception e) {

                    System.out.println("Connection closed.");
                }
            });

            receberMensagens.start();

            while (true) {

                String mensagem = scanner.nextLine();

                if (mensagem.equalsIgnoreCase("exit")) {

                    break;
                }

                saida.println(mensagem);
            }

            socket.close();
            scanner.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}