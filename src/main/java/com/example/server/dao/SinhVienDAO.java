package com.example.server.dao;

import com.example.comon.SinhVien;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {
    private Connection conn;

    public SinhVienDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/qlsv", "root", "1234"); // đổi user/pass
    }

    public List<SinhVien> getAll() throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM sinhvien";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            list.add(new SinhVien(
                    rs.getInt("id"),
                    rs.getString("hoten"),
                    rs.getString("lop"),
                    rs.getString("ngaysinh")));
        }
        return list;
    }

    public void insert(SinhVien sv) throws Exception {
        String sql = "INSERT INTO sinhvien(hoten, lop, ngaysinh) VALUES (?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, sv.getHoTen());
        ps.setString(2, sv.getLop());
        ps.setString(3, sv.getNgaySinh());
        ps.executeUpdate();
    }

    public void update(SinhVien sv) throws Exception {
        String sql = "UPDATE sinhvien SET hoten=?, lop=?, ngaysinh=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, sv.getHoTen());
        ps.setString(2, sv.getLop());
        ps.setString(3, sv.getNgaySinh());
        ps.setInt(4, sv.getId());
        ps.executeUpdate();
    }

    public void delete(int id) throws Exception {
        String sql = "DELETE FROM sinhvien WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
