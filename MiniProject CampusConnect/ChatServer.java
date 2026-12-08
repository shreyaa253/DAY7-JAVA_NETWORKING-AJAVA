import java.io.*;
import java.net.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ChatServer {

    private static final int PORT = 5000;

    private static Set<ClientHandler> clients =
            ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       CAMPUS CONNECT SERVER");
        System.out.println("====================================");

        try (ServerSocket server =
                     new ServerSocket(PORT)) {

            System.out.println("Server started successfully!");
            System.out.println("Waiting for clients...");

            while (true) {

                Socket socket = server.accept();

                ClientHandler client =
                        new ClientHandler(socket);

                clients.add(client);

                Thread thread = new Thread(client);
                thread.start();
            }

        } catch (IOException e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }

    public static void broadcast(String message) {

        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }

        System.out.println(message);
    }

    static class ClientHandler implements Runnable {

        private Socket socket;
        private PrintWriter out;
        private String username = "Guest";

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {

            try {

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

                out = new PrintWriter(
                    socket.getOutputStream(), true);

                sendMessage("SYSTEM|Enter your username:");

                username = in.readLine();

                if (username == null || username.isBlank()) {
                    username = "Guest" + socket.getPort();
                }

                username = username.trim().replace("|", "");

                sendMessage("SYSTEM|Welcome to Campus Connect, " + username + "!");

                broadcast("SYSTEM|" + username + " joined the chat.");

                String message;

                while ((message = in.readLine()) != null) {

                    if (message.equalsIgnoreCase("/quit")) {
                        break;
                    }

                    if (message.equalsIgnoreCase("/help")) {
                        sendMessage("SYSTEM|Commands: /help, /users, /quit");
                    }

                    else if (message.equalsIgnoreCase("/users")) {

                        StringBuilder users =
                                new StringBuilder("Online Users: ");

                        for (ClientHandler client : clients) {
                            users.append(client.username).append(" ");
                        }

                        sendMessage("SYSTEM|" + users);
                    }

                    else if (!message.isBlank()) {

                        String time = LocalTime.now().format(
                            DateTimeFormatter.ofPattern("HH:mm:ss"));

                        broadcast("MESSAGE|" + time + "|" +
                                username + "|" + message);
                    }
                }

            } catch (IOException e) {

                System.out.println("Connection lost: " + username);

            } finally {

                clients.remove(this);

                broadcast("SYSTEM|" + username + " left the chat.");

                try {
                    socket.close();
                } catch (IOException e) {
                    System.out.println("Socket closing error.");
                }
            }
        }

        synchronized void sendMessage(String message) {

            if (out != null) {
                out.println(message);
            }
        }
    }
}
