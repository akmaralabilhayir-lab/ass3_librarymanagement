package repository;

import model.Category;
import utils.DatabaseConnection;
import exception.DatabaseOperationException;

import java.sql.*;

public class CategoryRepository {
    public int create(Category category) {
        String sql = "INSERT INTO category(name) VALUES (?) RETURNING id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, category.getName());
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new DatabaseOperationException(e.getMessage());
        }
    }

    public Category getById(int id) {
        String sql = "SELECT * FROM category WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return new Category(
                        rs.getInt("id"),
                        rs.getString("name")
                );
            return null;
        } catch (SQLException e) {
            throw new DatabaseOperationException(e.getMessage());
        }
    }
}


