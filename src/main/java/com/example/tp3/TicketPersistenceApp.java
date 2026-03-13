package com.example.tp3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;

// TODO-1 : créer la classe TicketPersistenceApp extends Application
public class TicketPersistenceApp extends Application {

    private TicketPersistenceService service;
    private TableView<SupportTicket> tableView;

    // Form fields
    private TextField titleField, customerField, searchField;
    private ComboBox<String> priorityBox, statusBox;
    private DatePicker datePicker;
    private TextArea descriptionArea;
    private CheckBox urgentCheck;
    private Label statusLabel;

    // Buttons
    private Button addButton, updateButton, deleteButton, resetButton, reloadButton, exportButton;

    @Override
    public void start(Stage primaryStage) {
        try {
            // TODO-2 : dans start(), appeler DatabaseManager.initializeDatabase()
            DatabaseManager.initializeDatabase();

            // TODO-3 : créer un TicketPersistenceService
            service = new TicketPersistenceService();

            // TODO-4 : créer tous les composants du formulaire
            createFormComponents();

            // TODO-5 : créer un TableView<SupportTicket> avec les colonnes
            createTableView();

            // TODO-6 : connecter la table au service.getTickets()
            tableView.setItems(service.getTickets());

            // TODO-7 : créer les boutons
            createButtons();

            // Layout
            VBox formBox = createFormLayout();
            HBox buttonBox = createButtonLayout();
            VBox searchBox = createSearchLayout();

            VBox mainLayout = new VBox(15);
            mainLayout.setPadding(new Insets(20));
            mainLayout.getChildren().addAll(
                new Label("Gestionnaire de Tickets Support") {{ getStyleClass().add("page-title"); }},
                searchBox,
                formBox,
                buttonBox,
                tableView,
                statusLabel
            );

            Scene scene = new Scene(mainLayout, 1000, 700);
            scene.getStylesheets().add(getClass().getResource("/com/example/tp3/ticket-persistence.css").toExternalForm());

            primaryStage.setTitle("Ticket Persistence App");
            primaryStage.setScene(scene);
            primaryStage.show();

            // TODO-16 : appliquer le fichier CSS - already done above

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createFormComponents() {
        titleField = new TextField();
        titleField.setPromptText("Titre");

        customerField = new TextField();
        customerField.setPromptText("Client");

        searchField = new TextField();
        searchField.setPromptText("Rechercher...");

        priorityBox = new ComboBox<>();
        priorityBox.getItems().addAll("Faible", "Moyenne", "Haute", "Critique");
        priorityBox.setValue("Moyenne");

        statusBox = new ComboBox<>();
        statusBox.getItems().addAll("Nouveau", "En cours", "Résolu");
        statusBox.setValue("Nouveau");

        datePicker = new DatePicker();
        datePicker.setValue(LocalDate.now());

        descriptionArea = new TextArea();
        descriptionArea.setPromptText("Description");
        descriptionArea.setPrefRowCount(3);

        urgentCheck = new CheckBox("Urgent");

        statusLabel = new Label("Prêt.");
        statusLabel.getStyleClass().add("status-label");
    }

    private void createTableView() {
        tableView = new TableView<>();

        TableColumn<SupportTicket, Number> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(data -> new javafx.beans.property.SimpleLongProperty(data.getValue().getId()));

        TableColumn<SupportTicket, String> titleCol = new TableColumn<>("Titre");
        titleCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));

        TableColumn<SupportTicket, String> customerCol = new TableColumn<>("Client");
        customerCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCustomerName()));

        TableColumn<SupportTicket, String> priorityCol = new TableColumn<>("Priorité");
        priorityCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPriority()));

        TableColumn<SupportTicket, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCreatedAt().toString()));

        TableColumn<SupportTicket, String> urgentCol = new TableColumn<>("Urgent");
        urgentCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().isUrgent() ? "Oui" : "Non"));

        TableColumn<SupportTicket, String> statusCol = new TableColumn<>("Statut");
        statusCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getStatus()));

        tableView.getColumns().addAll(idCol, titleCol, customerCol, priorityCol, dateCol, urgentCol, statusCol);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // TODO-11 : au clic sur une ligne du tableau : remplir le formulaire
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                fillFormFromTicket(newSelection);
            }
        });
    }

    private void createButtons() {
        addButton = new Button("Ajouter");
        updateButton = new Button("Modifier");
        deleteButton = new Button("Supprimer");
        resetButton = new Button("Réinitialiser");
        reloadButton = new Button("Recharger");
        exportButton = new Button("Exporter CSV");

        // TODO-8 : au clic sur addButton
        addButton.setOnAction(e -> handleAdd());

        // TODO-9 : au clic sur updateButton
        updateButton.setOnAction(e -> handleUpdate());

        // TODO-10 : au clic sur deleteButton
        deleteButton.setOnAction(e -> handleDelete());

        // TODO-12 : au clic sur reloadButton
        reloadButton.setOnAction(e -> handleReload());

        // TODO-13 : au clic sur resetButton
        resetButton.setOnAction(e -> handleReset());

        // TODO-14 : au clic sur exportButton
        exportButton.setOnAction(e -> handleExport());
    }

    private VBox createFormLayout() {
        VBox form = new VBox(10);
        form.getChildren().addAll(
            new HBox(10, new Label("Titre:"), titleField),
            new HBox(10, new Label("Client:"), customerField),
            new HBox(10, new Label("Priorité:"), priorityBox, new Label("Statut:"), statusBox),
            new HBox(10, new Label("Date:"), datePicker, urgentCheck),
            new HBox(10, new Label("Description:"), descriptionArea)
        );
        return form;
    }

    private HBox createButtonLayout() {
        HBox buttons = new HBox(10);
        buttons.getChildren().addAll(addButton, updateButton, deleteButton, resetButton, reloadButton, exportButton);
        return buttons;
    }

    private VBox createSearchLayout() {
        VBox search = new VBox(5);
        search.getChildren().addAll(
            new Label("Recherche:"),
            searchField
        );

        // TODO-15 : sur searchField, filtrer la table via service.search(...)
        searchField.textProperty().addListener((obs, oldText, newText) -> {
            if (newText.trim().isEmpty()) {
                tableView.setItems(service.getTickets());
            } else {
                tableView.setItems(javafx.collections.FXCollections.observableArrayList(service.search(newText)));
            }
        });

        return search;
    }

    private void handleAdd() {
        try {
            SupportTicket ticket = new SupportTicket(
                titleField.getText().trim(),
                customerField.getText().trim(),
                priorityBox.getValue(),
                datePicker.getValue(),
                descriptionArea.getText().trim(),
                urgentCheck.isSelected(),
                statusBox.getValue()
            );
            service.createTicket(ticket);
            statusLabel.setText("Ticket ajouté.");
            handleReset();
        } catch (Exception e) {
            statusLabel.setText("Erreur: " + e.getMessage());
        }
    }

    private void handleUpdate() {
        SupportTicket selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Sélectionnez un ticket à modifier.");
            return;
        }
        try {
            SupportTicket updated = new SupportTicket(
                selected.getId(),
                titleField.getText().trim(),
                customerField.getText().trim(),
                priorityBox.getValue(),
                datePicker.getValue(),
                descriptionArea.getText().trim(),
                urgentCheck.isSelected(),
                statusBox.getValue()
            );
            service.updateTicket(updated);
            statusLabel.setText("Ticket modifié.");
        } catch (Exception e) {
            statusLabel.setText("Erreur: " + e.getMessage());
        }
    }

    private void handleDelete() {
        SupportTicket selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Sélectionnez un ticket à supprimer.");
            return;
        }
        service.deleteTicket(selected.getId());
        statusLabel.setText("Ticket supprimé.");
        handleReset();
    }

    private void handleReload() {
        service.refresh();
        statusLabel.setText("Données rechargées.");
    }

    private void handleReset() {
        titleField.clear();
        customerField.clear();
        priorityBox.setValue("Moyenne");
        statusBox.setValue("Nouveau");
        datePicker.setValue(LocalDate.now());
        descriptionArea.clear();
        urgentCheck.setSelected(false);
        tableView.getSelectionModel().clearSelection();
        statusLabel.setText("Prêt.");
    }

    private void handleExport() {
        try {
            String filePath = "exports/tickets_export.csv";
            TicketExporter.exportToCsv(service.getTickets(), filePath);
            statusLabel.setText("Exporté vers " + filePath);
        } catch (Exception e) {
            statusLabel.setText("Erreur export: " + e.getMessage());
        }
    }

    private void fillFormFromTicket(SupportTicket ticket) {
        titleField.setText(ticket.getTitle());
        customerField.setText(ticket.getCustomerName());
        priorityBox.setValue(ticket.getPriority());
        statusBox.setValue(ticket.getStatus());
        datePicker.setValue(ticket.getCreatedAt());
        descriptionArea.setText(ticket.getDescription());
        urgentCheck.setSelected(ticket.isUrgent());
    }

    public static void main(String[] args) {
        launch(args);
    }
}