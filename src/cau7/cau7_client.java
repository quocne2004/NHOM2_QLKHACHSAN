/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author Administrator
 */
public class cau7_client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 80;

        try (Socket socket = new Socket(host, port);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter writer = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            System.out.print("Nhap noi dung gui den Server: ");
            String message = console.readLine();

            
            writer.println(message);

            
            String response = reader.readLine();
            System.out.println("Server phan hoi: " + response);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
