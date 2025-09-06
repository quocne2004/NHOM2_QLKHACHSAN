/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cau9;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

/**
 *
 * @author Administrator
 */
public class cau9_client {
      public static void main(String[] args) {
        String host = "127.0.0.1";
        int port = 6001;

        try (Socket socket = new Socket(host, port)) {
            PrintWriter writer = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
            String message = "Hello Server - Thoi gian hien tai: " + LocalDateTime.now();
            writer.println(message);
            System.out.println("Da gui du lieu: " + message);

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
