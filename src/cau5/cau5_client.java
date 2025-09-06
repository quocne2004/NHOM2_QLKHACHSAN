/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau5_client {
     public static void main(String[] args) {
        String hostname = "localhost";
        int port = 1234;

        try (Socket socket = new Socket(hostname, port)) {
            System.out.println("Đã kết nối đến Server.");

            // Nhập số từ bàn phím
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Nhập một số: ");
            String number = console.readLine();

            // Gửi số đến Server
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            writer.println(number);

            System.out.println("Đã gửi số " + number + " đến Server.");

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
