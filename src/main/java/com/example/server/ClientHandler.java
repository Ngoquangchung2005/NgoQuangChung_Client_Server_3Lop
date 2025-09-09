package com.example.server;


import com.example.server.dao.SinhVienDAO;
import com.example.comon.SinhVien;
import java.io.*;
import java.net.Socket;
import java.util.List;

public class ClientHandler extends Thread {
    private Socket socket;
    private SinhVienDAO dao;
    private List<ClientHandler> clients;
    private ObjectOutputStream oos;

    public ClientHandler(Socket socket, SinhVienDAO dao, List<ClientHandler> clients) {
        this.socket = socket;
        this.dao = dao;
        this.clients = clients;
    }

    @Override
    public void run() {
        try {
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            oos = new ObjectOutputStream(socket.getOutputStream());

            // Gửi DSSV ban đầu
            sendList(dao.getAll());

            while (true) {
                Object obj = ois.readObject();
                if (obj instanceof SinhVien) {
                    SinhVien sv = (SinhVien) obj;
                    if (sv.getId() == 0) dao.insert(sv);
                    else dao.update(sv);
                } else if (obj instanceof Integer) {
                    dao.delete((Integer) obj);
                }
                ServerApp.broadcast(dao.getAll());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendList(List<SinhVien> list) {
        try {
            oos.reset();
            oos.writeObject(list);
            oos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

