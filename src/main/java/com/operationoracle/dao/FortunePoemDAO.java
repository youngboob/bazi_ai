package com.operationoracle.dao;

import com.operationoracle.models.FortunePoem;

import javax.sql.DataSource;
import java.sql.*;


public class FortunePoemDAO {
    private final DataSource dataSource;

    public FortunePoemDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public FortunePoem findById(int id) throws SQLException {
        String sql = "SELECT * FROM fortune_poems WHERE id =?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    FortunePoem poem = new FortunePoem();
                    poem.setId(rs.getInt("id"));
                    poem.setPoemText(rs.getString("poem_text"));
                    poem.setCategory(rs.getString("category"));
                    return poem;
                }
            }
        }
        return null;
    }
}