import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) {
        try {
            // Connect to server computer
            Socket socket = new Socket("localhost", 5000);

            System.out.println("Connected to Chat Server!");
            System.out.println("Start chatting...");
            System.out.println("Type /exit to leave the chat.\n");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            // Thread to receive messages from server
            Thread receiveThread = new Thread(() -> {
                try {
                    String message;

                    while ((message = input.readLine()) != null) {
                        if (message.equalsIgnoreCase("/exit")) {
                            System.out.println("\nServer left the chat.");
                            socket.close();
                            break;
                        }

                        System.out.println("\nServer: " + message);
                        System.out.print("You: ");
                    }
                } catch (IOException e) {
                    System.out.println("\nServer disconnected.");
                }
            });

            receiveThread.setDaemon(true);
            receiveThread.start();

            // Main thread to send messages to server
            Scanner sc = new Scanner(System.in);

            while (!socket.isClosed()) {
                System.out.print("You: ");

                String message = sc.nextLine();
                output.println(message);

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }
            }

            socket.close();
            System.out.println("Chat ended.");

        } catch (IOException e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}