package JavaNetworking;

import java.net.*;
import java.io.*;

public class TCPServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);

            System.out.println("Server waiting for client...");

            Socket socket = server.accept();

            System.out.println("Client connected!");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true);

            String message = input.readLine();

            System.out.println("Client says: " + message);

            output.println("Hello Client! Message received.");

            socket.close();
            server.close();

        } catch (IOException e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}