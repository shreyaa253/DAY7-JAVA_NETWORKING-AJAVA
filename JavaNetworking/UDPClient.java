package JavaNetworking;

import java.net.*;

public class UDPClient {
    public static void main(String[] args) {
        try {
            DatagramSocket client = new DatagramSocket();

            InetAddress address = InetAddress.getByName("localhost");

            String message = "Hello Server!";

            byte[] sendData = message.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(
                sendData, sendData.length, address, 6000);

            client.send(sendPacket);

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                new DatagramPacket(receiveData, receiveData.length);

            client.receive(receivePacket);

            String response = new String(
                receivePacket.getData(), 0,
                receivePacket.getLength());

            System.out.println("Server says: " + response);

            client.close();

        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}