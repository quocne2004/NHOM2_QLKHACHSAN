/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau8;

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
public class cau8_server {

    public static void main(String[] argv)  {
        int port = 8080;
        
        try(ServerSocket serverSocket = new ServerSocket(port)){
            
             System.out.println("Server dang chay va cho Client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client da ket noi: " + socket.getInetAddress());
            
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            String message = reader.readLine();
            System.out.println("Thong diep nhan duoc tu Client: " + message);
            socket.close();
       } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
