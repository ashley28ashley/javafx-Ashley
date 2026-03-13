package com.example.tp3;

import java.time.LocalDate;

public class TicketPersistenceServiceTests {

    public static void main(String[] args) {
        try {
            // TODO-1 : initialiser la base
            DatabaseManager.initializeDatabase();

            // TODO-2 : créer un TicketPersistenceService
            TicketPersistenceService service = new TicketPersistenceService();

            // TODO-3 : vider la table
            service.deleteAllTickets();

            // TODO-4 : créer deux tickets
            SupportTicket ticket1 = new SupportTicket(
                "Ticket 1",
                "Customer A",
                "Haute",
                LocalDate.now(),
                "Description 1",
                false,
                "Nouveau"
            );
            SupportTicket ticket2 = new SupportTicket(
                "Ticket 2",
                "Customer B",
                "Critique",
                LocalDate.now(),
                "Description 2",
                true,
                "En cours"
            );

            service.createTicket(ticket1);
            service.createTicket(ticket2);

            // TODO-5 : vérifier le contenu de l'ObservableList
            assert service.getTickets().size() == 2 : "Should have 2 tickets";

            // TODO-6 : tester search("mot-clé")
            var searchResults = service.search("Customer");
            assert searchResults.size() == 2 : "Should find both tickets";

            searchResults = service.search("Customer A");
            assert searchResults.size() == 1 : "Should find one ticket";

            // TODO-7 : tester deleteAllTickets()
            service.deleteAllTickets();
            assert service.getTickets().isEmpty() : "Should be empty after delete all";

            System.out.println("All Service tests passed!");

        } catch (Exception e) {
            System.err.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}