package repository;

import model.Author;
import utils.DatabaseConnection;
import exception.DatabaseOperationException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class AuthorRepository {
    public void create(Author author) {
        String sql = "INSERT INTO  author(name) VALUES (?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, author.getInfo());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) author.setId(rs.getInt(1));
        } catch (SQLException e) {
            throw new DatabaseOperationException(e.getMessage());
        }
    }
    public List<Author> getAll() {
        String sql = "SELECT * FROM author";
        List<Author> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
         while(rs.next())
             list.add(new Author(rs.getInt("id"), rs.getString("name")));
                return list;
            } catch (SQLException e) {
                throw new DatabaseOperationException(e.getMessage());
            }
    }

    public Author getById(int id) {
        String sql = "SELECT * FROM authors WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
        PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next())
             return new Author(rs.getInt("id"), rs.getString("Name"));
        return null;
        } catch(SQLException e) {
            throw new DatabaseOperationException(e.getMessage());
            }
    }

    public void update(int id, Author author) {
        String sql = "UPDATE authors set name=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, author.getName());
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException(e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELTE FROM authors WHERE id=?";
        try(Connection c = DatabaseConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException(e.getMessage());
        }
    }

    public boolean existsByName(String name) {
        String sql = "SELECT 1 FROM authors WHERE name=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(SQLException e) {
            throw new DatabaseOperationException(e.getMessage());
        }
    }
}


