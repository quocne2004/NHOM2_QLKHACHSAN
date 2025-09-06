/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau4;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau4 {

    public static void main(String[] args) throws IOException {
        
         try (Socket socket = new Socket("localhost", 1234)) {
            System.out.println("hello");
            OutputStream os = socket.getOutputStream();
            os.write("hello\r\n".getBytes());
            os.flush();
            System.out.println("dang hoat dong");
        } catch (IOException e) {
            System.out.println("tat ket noi");
        }
    }
}
