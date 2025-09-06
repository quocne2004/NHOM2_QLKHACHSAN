/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau6;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau6 {

    public static void main(String[] argv) throws Exception {
        int port = 1234;
        ServerSocket srv = new ServerSocket(port);
// Chờ đợi để kết nối từ Client
        Socket socket = srv.accept();
        BufferedReader rd = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String str;
        while ((str = rd.readLine()) != null) {
            System.out.println(str);
        }
        rd.close();
    }

}
