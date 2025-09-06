/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau1;

import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/**
 *
 * @author Administrator
 */
public class cau1 {
    public static void main(String[] args) throws UnknownHostException, IOException {
        InetAddress iAddr = InetAddress.getByName("www.duytan.edu.vn");
        int port=80;
     Socket socket= new Socket(iAddr,port);
    }
}
