package com.example.tp3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;

// TODO-1 : créer une classe utilitaire finale TicketExporter
public final class TicketExporter {

    private TicketExporter() {
        // Utility class
    }

    // TODO-2 : créer une méthode exportToCsv(Collection<SupportTicket> tickets, String filePath)
    public static void exportToCsv(Collection<SupportTicket> tickets, String filePath) throws IOException {
        Path path = Paths.get(filePath);
        // TODO-3 : créer le dossier parent si nécessaire
        Files.createDirectories(path.getParent());

        // TODO-4 : écrire un en-tête CSV
        StringBuilder csv = new StringBuilder();
        csv.append("id;title;customer_name;priority;created_at;description;urgent;status\n");

        // TODO-5 : écrire chaque ticket sous forme de ligne
        for (SupportTicket ticket : tickets) {
            csv.append(ticket.getId()).append(";")
               .append(escapeCsv(ticket.getTitle())).append(";")
               .append(escapeCsv(ticket.getCustomerName())).append(";")
               .append(escapeCsv(ticket.getPriority())).append(";")
               .append(ticket.getCreatedAt()).append(";")
               .append(escapeCsv(ticket.getDescription())).append(";")
               .append(ticket.isUrgent() ? "1" : "0").append(";")
               .append(escapeCsv(ticket.getStatus())).append("\n");
        }

        Files.writeString(path, csv.toString());
    }

    private static String escapeCsv(String value) {
        if (value.contains(";") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}