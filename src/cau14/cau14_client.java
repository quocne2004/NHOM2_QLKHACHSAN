/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cau14;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 *
 * @author Administrator
 */
public class cau14_client {

    public static void main(String args[]) {
        try (Socket skt = new Socket("localhost", 1234)) {

            BufferedReader in = new BufferedReader(new InputStreamReader(skt.getInputStream()));
            System.out.print("Du lieu da nhan: \n");
//            while (!in.ready()) {
//                System.out.println(in.readLine()); // Doc mot dong va in no ra man hinh
//                System.out.print("\n");
//                in.close();
//            }
            System.out.println("Thong diep tu Server: " + in.readLine());
            skt.close();

//                skt.close();
        } catch (IOException e) {
            System.out.print("He thong khong lam viec!\n");
        }
    }

}
