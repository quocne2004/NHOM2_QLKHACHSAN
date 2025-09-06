/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau5_server {
     public static void main(String[] args) {
        int port = 1234;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server đang chạy và chờ Client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client đã kết nối: " + socket.getInetAddress());

            // Đọc dữ liệu từ Client
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String numberStr = reader.readLine();
            System.out.println("Nhận số từ Client: " + numberStr);

            socket.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
