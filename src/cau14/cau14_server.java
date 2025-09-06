/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau14;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau14_server {

    public static void main(String args[]) {
        String data = "Alo Xinh xin chao cac ban tu Da Nang!";
        
        try( ServerSocket srvr = new ServerSocket(1234)) {
               System.out.print("May chu dang mo......\n");
               
               //server chấp nhận client khi client được bật
            Socket skt = srvr.accept();
            System.out.print("May chu da duoc ket noi!\n");
            PrintWriter out = new PrintWriter(skt.getOutputStream(), true);
            System.out.print("Du lieu se gui di cho may tram: '" + data + "'\n");
            out.print(data);
            out.close();
            skt.close();
            srvr.close();
        } catch (IOException e) {
            System.out.print("He thong khong lam viec!\n");
        }
    }

}
