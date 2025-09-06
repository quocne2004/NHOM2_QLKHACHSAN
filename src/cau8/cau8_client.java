/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau8;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau8_client {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 8080;

        try ( Socket socket = new Socket(host, port)) {
            BufferedWriter wr = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            wr.write("I love you ");
            wr.flush();
             System.out.println("Da gui thong diep: I love you");
        socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
