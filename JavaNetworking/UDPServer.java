package JavaNetworking;

import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        try {
            DatagramSocket server = new DatagramSocket(6000);

            System.out.println("UDP Server Waiting...");

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                new DatagramPacket(receiveData, receiveData.length);

            server.receive(receivePacket);

            String message = new String(
                receivePacket.getData(), 0,
                receivePacket.getLength());

            System.out.println("Client says: " + message);

            String reply = "Hello Client!";

            byte[] sendData = reply.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(
                sendData,
                sendData.length,
                receivePacket.getAddress(),
                receivePacket.getPort());

            server.send(sendPacket);

            server.close();

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}