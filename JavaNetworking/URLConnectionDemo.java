package JavaNetworking;

import java.net.*;
import java.io.*;

public class URLConnectionDemo {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.google.com");

            URLConnection connection = url.openConnection();

            System.out.println("Content Type: "
                    + connection.getContentType());

            System.out.println("Content Length: "
                    + connection.getContentLength());

            System.out.println("Date: "
                    + connection.getDate());

            System.out.println("Connection Successful!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}