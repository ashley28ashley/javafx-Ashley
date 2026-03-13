package com.example.tp3;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SQLiteTicketDao implements TicketDao {

    // TODO-1 : créer une méthode privée mapRow(ResultSet rs) pour convertir une ligne SQL en SupportTicket
    private SupportTicket mapRow(ResultSet rs) throws SQLException {
        long id = rs.getLong("id");
        String title = rs.getString("title");
        String customerName = rs.getString("customer_name");
        String priority = rs.getString("priority");
        LocalDate createdAt = LocalDate.parse(rs.getString("created_at"));
        String description = rs.getString("description");
        boolean urgent = rs.getInt("urgent") == 1;
        String status = rs.getString("status");
        return new SupportTicket(id, title, customerName, priority, createdAt, description, urgent, status);
    }

    @Override
    public SupportTicket insert(SupportTicket ticket) {
        // TODO-2 : insérer le ticket avec un PreparedStatement
        // TODO-3 : récupérer la generated key
        // TODO-4 : retourner ticket.withId(idGenere)
        String sql = "INSERT INTO support_tickets (title, customer_name, priority, created_at, description, urgent, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, ticket.getTitle());
            stmt.setString(2, ticket.getCustomerName());
            stmt.setString(3, ticket.getPriority());
            stmt.setString(4, ticket.getCreatedAt().toString());
            stmt.setString(5, ticket.getDescription());
            stmt.setInt(6, ticket.isUrgent() ? 1 : 0);
            stmt.setString(7, ticket.getStatus());
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    long id = keys.getLong(1);
                    return ticket.withId(id);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert ticket", e);
        }
        throw new RuntimeException("Failed to insert ticket");
    }

    @Override
    public List<SupportTicket> findAll() {
        // TODO-5 : lire toutes les lignes triées par id DESC
        String sql = "SELECT * FROM support_tickets ORDER BY id DESC";
        List<SupportTicket> tickets = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                tickets.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find all tickets", e);
        }
        return tickets;
    }

    @Override
    public Optional<SupportTicket> findById(long id) {
        // TODO-6 : rechercher un ticket par son id
        String sql = "SELECT * FROM support_tickets WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find ticket by id", e);
        }
        return Optional.empty();
    }

    @Override
    public List<SupportTicket> searchByTitleOrCustomer(String keyword) {
        // TODO-7 : rechercher avec LIKE sur title et customer_name
        String sql = "SELECT * FROM support_tickets WHERE title LIKE ? OR customer_name LIKE ? ORDER BY id DESC";
        List<SupportTicket> tickets = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String pattern = "%" + keyword + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    tickets.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to search tickets", e);
        }
        return tickets;
    }

    @Override
    public void update(SupportTicket ticket) {
        // TODO-8 : mettre à jour les colonnes sauf l'id
        String sql = "UPDATE support_tickets SET title = ?, customer_name = ?, priority = ?, created_at = ?, description = ?, urgent = ?, status = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, ticket.getTitle());
            stmt.setString(2, ticket.getCustomerName());
            stmt.setString(3, ticket.getPriority());
            stmt.setString(4, ticket.getCreatedAt().toString());
            stmt.setString(5, ticket.getDescription());
            stmt.setInt(6, ticket.isUrgent() ? 1 : 0);
            stmt.setString(7, ticket.getStatus());
            stmt.setLong(8, ticket.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update ticket", e);
        }
    }

    @Override
    public void deleteById(long id) {
        // TODO-9 : supprimer par id
        String sql = "DELETE FROM support_tickets WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete ticket by id", e);
        }
    }

    @Override
    public void deleteAll() {
        // TODO-10 : supprimer toutes les lignes
        String sql = "DELETE FROM support_tickets";
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete all tickets", e);
        }
    }
}