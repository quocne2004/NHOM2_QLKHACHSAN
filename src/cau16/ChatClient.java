/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cau16;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author Administrator
 */
public class ChatClient extends JFrame {
    private JTextArea txtArea;
    private JTextField txtMessage;
    private JButton btnSend;
    private PrintWriter out;
    private BufferedReader in;
    private Socket socket;

    public ChatClient() {
        setTitle("Client Chat");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        txtArea = new JTextArea();
        txtArea.setEditable(false);
        txtMessage = new JTextField();
        btnSend = new JButton("Gửi");

        JScrollPane scrollPane = new JScrollPane(txtArea);

        add(scrollPane, "Center");
        JPanel panel = new JPanel(new java.awt.BorderLayout());
        panel.add(txtMessage, "Center");
        panel.add(btnSend, "East");
        add(panel, "South");

        btnSend.addActionListener(e -> {
            String msg = txtMessage.getText();
            if (!msg.isEmpty()) {
                out.println(msg);
                txtArea.append("Client: " + msg + "\n");
                txtMessage.setText("");
            }
        });

        setVisible(true);

        new Thread(this::connectToServer).start();
    }

    private void connectToServer() {
        try {
            socket = new Socket("localhost", 12345);
            txtArea.append("Kết nối server thành công!\n");

            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            String line;
            while ((line = in.readLine()) != null) {
                txtArea.append("Server: " + line + "\n");
            }
        } catch (IOException e) {
            txtArea.append("Lỗi client: " + e.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        new ChatClient();
    }
}
