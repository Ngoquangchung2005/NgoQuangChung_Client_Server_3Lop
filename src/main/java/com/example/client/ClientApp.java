package com.example.client;



import com.example.comon.SinhVien;
import javax.swing.*;
import java.io.*;
import java.net.Socket;
import java.util.List;

public class ClientApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ClientUI().setVisible(true);
        });
    }
}
