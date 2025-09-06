/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class client {
    public static void main(String[] args) {
        String host="localhost";
        int port= 1234;
      
        try(Socket client= new Socket(host,port)) {
            
             BufferedReader br= new BufferedReader(new InputStreamReader(client.getInputStream()));
           
         
              System.out.println("Thong diep tu Server: "+br.readLine());
             
              client.close();
            
             
            
        } catch (IOException e) {
           e.printStackTrace();
        }
    }
}
