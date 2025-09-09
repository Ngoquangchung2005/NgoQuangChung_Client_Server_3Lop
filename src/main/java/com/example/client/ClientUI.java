package com.example.client;

import com.example.comon.SinhVien;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.net.Socket;
import java.util.List;

public class ClientUI extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private ObjectOutputStream oos;

    // Ô nhập liệu
    private JTextField txtId, txtHoTen, txtLop, txtNgaySinh;

    public ClientUI() {
        setTitle("Quản lý Sinh viên - Client");
        setSize(800, 600);
        setLocationRelativeTo(null); // giữa màn hình
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ==== Bảng hiển thị sinh viên ====
        model = new DefaultTableModel(new String[]{"ID", "Họ tên", "Lớp", "Ngày sinh"}, 0);
        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ==== Panel nhập liệu ====
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(new TitledBorder("Thông tin sinh viên"));

        inputPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        txtId.setEditable(false); // ID do server sinh ra
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("Họ tên:"));
        txtHoTen = new JTextField();
        inputPanel.add(txtHoTen);

        inputPanel.add(new JLabel("Lớp:"));
        txtLop = new JTextField();
        inputPanel.add(txtLop);

        inputPanel.add(new JLabel("Ngày sinh (yyyy-MM-dd):"));
        txtNgaySinh = new JTextField();
        inputPanel.add(txtNgaySinh);

        // ==== Panel nút ====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnThem = new JButton("➕ Thêm");
        JButton btnSua = new JButton("✏️ Sửa");
        JButton btnXoa = new JButton("🗑 Xóa");

        Font btnFont = new Font("Segoe UI", Font.BOLD, 14);
        for (JButton btn : new JButton[]{btnThem, btnSua, btnXoa}) {
            btn.setFont(btnFont);
            btn.setPreferredSize(new Dimension(100, 35));
        }

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);

        // Gom form + nút
        JPanel southPanel = new JPanel(new BorderLayout(10, 10));
        southPanel.add(inputPanel, BorderLayout.CENTER);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(southPanel, BorderLayout.SOUTH);

        // ==== Kết nối server ====
        try {
            Socket socket = new Socket("localhost", 12345);
            oos = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

            // Thread nhận dữ liệu
            new Thread(() -> {
                try {
                    while (true) {
                        Object obj = ois.readObject();
                        if (obj instanceof List) {
                            List<SinhVien> list = (List<SinhVien>) obj;
                            updateTable(list);
                        }
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Mất kết nối server!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }).start();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không kết nối được server!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        // ==== Xử lý nút ====
        btnThem.addActionListener(e -> themSinhVien());
        btnSua.addActionListener(e -> suaSinhVien());
        btnXoa.addActionListener(e -> xoaSinhVien());

        // Bấm vào 1 dòng trong bảng
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtId.setText(model.getValueAt(row, 0).toString());
                    txtHoTen.setText(model.getValueAt(row, 1).toString());
                    txtLop.setText(model.getValueAt(row, 2).toString());
                    txtNgaySinh.setText(model.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void updateTable(List<SinhVien> list) {
        SwingUtilities.invokeLater(() -> {
            model.setRowCount(0);
            for (SinhVien sv : list) {
                model.addRow(new Object[]{sv.getId(), sv.getHoTen(), sv.getLop(), sv.getNgaySinh()});
            }
        });
    }

    private void themSinhVien() {
        try {
            SinhVien sv = new SinhVien(0, txtHoTen.getText(), txtLop.getText(), txtNgaySinh.getText());
            oos.writeObject(sv);
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void suaSinhVien() {
        try {
            int id = Integer.parseInt(txtId.getText());
            SinhVien sv = new SinhVien(id, txtHoTen.getText(), txtLop.getText(), txtNgaySinh.getText());
            oos.writeObject(sv);
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void xoaSinhVien() {
        try {
            int id = Integer.parseInt(txtId.getText());
            oos.writeObject(id);
            oos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
