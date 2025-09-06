/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cau15;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Calendar;
import java.util.GregorianCalendar;

/**
 *
 * @author Administrator
 */
public class cau15_server extends Thread {

    public static void main(String[] args) {
        int port = 12345; // cổng server lắng nghe
        
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server dang cho client ket noi tai port " + port + " ...");

            Socket socket = serverSocket.accept(); // chấp nhận client
            System.out.println("Client da ket noi: " + socket.getInetAddress());

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("Chuoi nhan dc tu Client: " + inputLine);
                if ("quit".equalsIgnoreCase(inputLine)) {
                    break; // thoát nếu client gõ quit
                }
                // đảo chuỗi
                String reversed = new StringBuilder(inputLine).reverse().toString();
                // gửi lại cho client
                out.println(reversed);
            }

            socket.close();
            System.out.println("Server dong ket noi.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
