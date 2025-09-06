/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau7;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author Administrator
 */
public class cau7_server {

    private final static int BUFSIZE = 20;

   public static void main(String[] args) {
        int port = 80; 
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server dang chay va cho Client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client da ket noi: " + socket.getInetAddress());

            
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter writer = new PrintWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);

           
            String message = reader.readLine();
            System.out.println("Nhan tu Client: " + message);

            
            writer.println("Da nhan: " + message);
            System.out.println("Da gui phan hoi den Client.");

            socket.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
