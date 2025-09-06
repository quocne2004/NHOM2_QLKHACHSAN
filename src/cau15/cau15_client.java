/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cau15;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class cau15_client {

    public static void main(String[] args) throws Exception {
        String serverAddress = "localhost"; // thay bằng IP của server thật nếu khác máy
        int port = 12345;

        try (Socket socket = new Socket(serverAddress, port)) {
            
            System.out.println("Da ket noi den server " + serverAddress + ":" + port);
            
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
         

            String userInput;
            while (true) {
                System.out.print("Nhap chuoi gui len server (go 'quit' de thoat): ");
                String message = console.readLine();

            
                    out.println(message);

                if ("quit".equalsIgnoreCase(message)) {
                    break; // thoát client
                }

                String response = in.readLine();
                System.out.println("Ket qua dao chuoi từ server: " + response);
            }

            System.out.println("Client thoat.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
