/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau2;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau2 {
    public static void main(String[] args) throws IOException {
        int c;
//        80 443 http
//        socket: tạo kết nối từ client đến server
        Socket s= new Socket("www.duytan.edu.vn",443);
        
        InputStream in = s.getInputStream();
        
        OutputStream out= s.getOutputStream();
        
        String str="adasdddss\n";
        
        //gawns chuooix qua byte
        byte buf[] = str.getBytes();
        
        //xuaats chuoi tu byte
        out.write(buf);
        
        while ((c=in.read())!=-1) {            
            System.out.print((char)c);
        }
        s.close();
    }
}
