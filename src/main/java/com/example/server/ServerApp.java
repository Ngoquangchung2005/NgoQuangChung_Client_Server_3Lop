package com.example.server;



import com.example.server.dao.SinhVienDAO;
import com.example.comon.SinhVien;

import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;

public class ServerApp {
    private static List<ClientHandler> clients = new ArrayList<>();
    private static SinhVienDAO dao;

    public static void main(String[] args) throws Exception {
        dao = new SinhVienDAO();
        ServerSocket server = new ServerSocket(12345);
        System.out.println("Server started...");

        while (true) {
            Socket socket = server.accept();
            System.out.println("New client connected: " + socket);
            ClientHandler ch = new ClientHandler(socket, dao, clients);
            clients.add(ch);
            ch.start();
        }
    }

    public static void broadcast(List<SinhVien> dssv) {
        for (ClientHandler ch : clients) {
            ch.sendList(dssv);
        }
    }
}
