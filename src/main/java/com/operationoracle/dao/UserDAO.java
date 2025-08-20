package com.operationoracle.dao;

import com.operationoracle.models.User;

import javax.sql.DataSource;
import java.sql.*;


public class UserDAO {
    private final DataSource dataSource;

    public UserDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void saveUser(User user) throws SQLException {
        String sql = "INSERT INTO users (username, password_hash, birth_date, birth_time) VALUES (?,?,?,?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPasswordHash());
            pstmt.setDate(3, user.getBirthDate());
            pstmt.setTime(4, user.getBirthTime());
            pstmt.executeUpdate();
        }
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username =?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setPasswordHash(rs.getString("password_hash"));
                    user.setBirthDate(rs.getDate("birth_date"));
                    user.setBirthTime(rs.getTime("birth_time"));
                    user.setBaziEightCharacters(rs.getString("bazi_eight_characters"));
                    return user;
                }
            }
        }
        return null;
    }

    public void updateBazi(int userId, String bazi) throws SQLException {
        String sql = "UPDATE users SET bazi_eight_characters =? WHERE id =?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, bazi);
            pstmt.setInt(2, userId);
            pstmt.executeUpdate();
        }
    }
}
