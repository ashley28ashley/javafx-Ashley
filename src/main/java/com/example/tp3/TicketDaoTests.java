package com.example.tp3;

import java.time.LocalDate;

public class TicketDaoTests {

    public static void main(String[] args) {
        try {
            // TODO-1 : initialiser la base
            DatabaseManager.initializeDatabase();

            // TODO-2 : créer un SQLiteTicketDao
            TicketDao dao = new SQLiteTicketDao();

            // TODO-3 : vider la table pour partir proprement
            dao.deleteAll();

            // TODO-4 : insérer un ticket
            SupportTicket ticket = new SupportTicket(
                "Test Ticket",
                "Test Customer",
                "Haute",
                LocalDate.now(),
                "Test description",
                true,
                "Nouveau"
            );
            SupportTicket inserted = dao.insert(ticket);

            // TODO-5 : vérifier que l'id est généré
            assert inserted.getId() > 0 : "ID should be generated";

            // TODO-6 : vérifier que findAll() retourne au moins un ticket
            var all = dao.findAll();
            assert all.size() >= 1 : "Should have at least one ticket";

            // TODO-7 : modifier le ticket puis vérifier la mise à jour
            SupportTicket updated = new SupportTicket(
                inserted.getId(),
                "Updated Title",
                inserted.getCustomerName(),
                inserted.getPriority(),
                inserted.getCreatedAt(),
                inserted.getDescription(),
                inserted.isUrgent(),
                inserted.getStatus()
            );
            dao.update(updated);
            var found = dao.findById(inserted.getId());
            assert found.isPresent() && "Updated Title".equals(found.get().getTitle()) : "Title should be updated";

            // TODO-8 : supprimer le ticket puis vérifier que la table est vide
            dao.deleteById(inserted.getId());
            assert dao.findAll().isEmpty() : "Table should be empty";

            // TODO-9 : afficher un message de succès
            System.out.println("All DAO tests passed!");

        } catch (Exception e) {
            System.err.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}