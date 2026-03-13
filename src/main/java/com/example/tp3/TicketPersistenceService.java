package com.example.tp3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class TicketPersistenceService {

    // TODO-1 : déclarer un TicketDao dao = new SQLiteTicketDao()
    private final TicketDao dao = new SQLiteTicketDao();

    // TODO-2 : déclarer une ObservableList<SupportTicket> tickets = FXCollections.observableArrayList()
    private final ObservableList<SupportTicket> tickets = FXCollections.observableArrayList();

    // TODO-3 : créer un constructeur qui appelle refresh()
    public TicketPersistenceService() {
        refresh();
    }

    // TODO-4 : créer getTickets()
    public ObservableList<SupportTicket> getTickets() {
        return tickets;
    }

    // TODO-5 : créer refresh() pour recharger depuis la base
    public void refresh() {
        tickets.clear();
        tickets.addAll(dao.findAll());
    }

    // TODO-6 : créer createTicket(SupportTicket ticket)
    // -> insérer via dao, ajouter/recharger la liste, retourner le ticket créé
    public SupportTicket createTicket(SupportTicket ticket) {
        SupportTicket created = dao.insert(ticket);
        refresh();
        return created;
    }

    // TODO-7 : créer updateTicket(SupportTicket ticket)
    public void updateTicket(SupportTicket ticket) {
        dao.update(ticket);
        refresh();
    }

    // TODO-8 : créer deleteTicket(long id)
    public void deleteTicket(long id) {
        dao.deleteById(id);
        refresh();
    }

    // TODO-9 : créer deleteAllTickets()
    public void deleteAllTickets() {
        dao.deleteAll();
        refresh();
    }

    // TODO-10 : créer search(String keyword) qui retourne une List<SupportTicket>
    public List<SupportTicket> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return dao.findAll();
        }
        return dao.searchByTitleOrCustomer(keyword.trim());
    }
}