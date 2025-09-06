/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau3;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 *
 * @author Administrator
 */
public class cau3 {

    public static void main(String[] args) {
        Socket theSocket;
        String host = "www.duytan.edu.vn";

        if (args.length > 0) {
            host = args[0];
        }
        for (int i = 0; i < 1024; i++) {
            try {
                System.out.println("Looking for " + i);
                theSocket = new Socket(host, i);
                System.out.println("Day la mot server tren port " + i + " cua " + host);
            } catch (UnknownHostException e) {
                System.err.println(" Khong ton tai server nao !");
                break;
            } catch (IOException e) {
                System.err.println("Khong ket noi duoc");
            }
        }

    }

}
