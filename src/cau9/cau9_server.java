/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cau9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author Administrator
 */
public class cau9_server {
       public static void main(String[] args) {
        int port = 6001;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server cho ket noi");
            Socket socket = serverSocket.accept();
            System.out.println("Client ket noi thanh cong");

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            String data = reader.readLine();
            System.out.println("Du lieu nhan duoc: " + data);

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
