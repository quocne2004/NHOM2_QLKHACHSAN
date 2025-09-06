/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class server {
    public static void main(String[] args) {
        String data ="he lo a la bo ne e!";
        try(ServerSocket server = new ServerSocket(1234)) {
            
            System.out.println("Server đang chờ kết nối client.....");
            //chấp nhận client
            Socket client = server.accept();
             System.out.println("Server đã kết nối đến client");
           
             //khởi tạo để in dữ liệu qua client
             PrintWriter pw= new PrintWriter(client.getOutputStream(),true);
              System.out.println("Đã gữi thông tin "+data+" qua client!");
              pw.print(data);
              pw.close();
              client.close();
              server.close();
             
            
        } catch (IOException e) {
           e.printStackTrace();
        }
    }
}
