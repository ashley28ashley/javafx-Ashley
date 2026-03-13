# TP 03 - Application JavaFX avec Persistance SQLite

## � Informations Étudiant
**Nom :** Tagne Negueko Ashley  
**Classe :** B3 dev
**Date :** 13 mars 2026

## ���📋 Vue d'ensemble

Cette application est un **gestionnaire de tickets support** développé en JavaFX avec persistance de données SQLite. Elle permet de créer, lire, modifier et supprimer des tickets de support technique de manière persistante.

## 🏗️ Architecture

L'application suit une architecture en couches bien séparées :

```
┌─────────────────┐
│   JavaFX UI     │  ← Interface utilisateur (TableView, formulaires)
├─────────────────┤
│   Service       │  ← Logique métier (TicketPersistenceService)
├─────────────────┤
│   DAO           │  ← Accès aux données (TicketDao, SQLiteTicketDao)
├─────────────────┤
│   SQLite DB     │  ← Base de données (tickets.db)
└─────────────────┘
```

### Composants principaux

- **`SupportTicket`** : Modèle métier représentant un ticket
- **`DatabaseManager`** : Gestionnaire de connexion SQLite
- **`TicketDao`** : Interface pour l'accès aux données
- **`SQLiteTicketDao`** : Implémentation concrète du DAO
- **`TicketPersistenceService`** : Service JavaFX avec ObservableList
- **`TicketPersistenceApp`** : Application JavaFX principale
- **`TicketExporter`** : Utilitaire d'export CSV

## 🎯 Fonctionnalités

### CRUD Complet
- ✅ **Créer** : Ajouter de nouveaux tickets via formulaire
- ✅ **Lire** : Afficher tous les tickets dans un TableView
- ✅ **Modifier** : Éditer les tickets existants
- ✅ **Supprimer** : Supprimer des tickets individuellement ou tous

### Fonctionnalités Avancées
- 🔍 **Recherche** : Filtrage par titre ou nom de client
- 💾 **Persistance** : Données sauvegardées automatiquement dans SQLite
- 📊 **Export CSV** : Export des tickets vers un fichier CSV
- 🎨 **Interface stylisée** : CSS moderne et responsive

## 🛠️ Technologies Utilisées

- **Java 21** : Langage de programmation
- **JavaFX 21** : Framework d'interface utilisateur
- **SQLite 3.42** : Base de données embarquée
- **Maven** : Gestionnaire de dépendances et build
- **JDBC** : API d'accès aux bases de données

## 🚀 Installation et Exécution

### Prérequis
- JDK 21+
- Maven 3.6+

### Lancement
```bash
# Compiler le projet
mvn clean compile

# Lancer l'application
mvn javafx:run
```

### Tests
```bash
# Tests DAO
mvn exec:java@run-dao-tests

# Tests Service
mvn exec:java@run-service-tests
```

## 📊 Structure de la Base de Données

```sql
CREATE TABLE support_tickets (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    customer_name TEXT NOT NULL,
    priority TEXT NOT NULL,
    created_at TEXT NOT NULL,
    description TEXT NOT NULL,
    urgent INTEGER NOT NULL,
    status TEXT NOT NULL
);
```

## 🔧 Patterns et Bonnes Pratiques

### DAO (Data Access Object)
Le pattern DAO isole complètement la logique d'accès aux données :
- **Interface** `TicketDao` pour définir le contrat
- **Implémentation** `SQLiteTicketDao` pour SQLite
- Possibilité de changer de SGBD sans modifier le reste de l'application

### Service Layer
Le `TicketPersistenceService` :
- Sert de pont entre l'interface JavaFX et le DAO
- Gère l'ObservableList pour les mises à jour automatiques de l'UI
- Centralise la logique métier

### Sécurité SQL
- Utilisation exclusive de `PreparedStatement`
- Protection contre les injections SQL
- Gestion correcte des ressources avec try-with-resources

## 🎨 Interface Utilisateur

### Fonctionnalités UI
- **TableView** avec colonnes : ID, Titre, Client, Priorité, Date, Urgent, Statut
- **Formulaire** avec champs pour tous les attributs du ticket
- **Boutons** : Ajouter, Modifier, Supprimer, Réinitialiser, Recharger, Exporter
- **Recherche** en temps réel
- **Sélection** automatique remplissage du formulaire

### Style CSS
- Design moderne avec dégradés
- Palette de couleurs cohérente
- Bordures arrondies et effets de survol
- Typographie Segoe UI

## 🧪 Tests

### Tests DAO
- Vérification de l'insertion avec génération d'ID
- Test des opérations CRUD
- Validation de la recherche

### Tests Service
- Test de l'ObservableList
- Vérification de la synchronisation UI/Base
- Test des méthodes de service

## 📈 Points Forts

### Avantages de l'Architecture
- **Maintenabilité** : Chaque couche a une responsabilité claire
- **Testabilité** : Possibilité de tester chaque couche indépendamment
- **Évolutivité** : Facile d'ajouter de nouvelles fonctionnalités
- **Sécurité** : Protection contre les vulnérabilités SQL

### Avantages de SQLite
- **Zéro configuration** : Pas de serveur à installer
- **Fichier unique** : Base de données dans un simple fichier
- **Portable** : Idéal pour les applications desktop
- **Performant** : Suffisant pour la plupart des applications métier

## 🔄 Flux de Données

1. **Saisie utilisateur** → Formulaire JavaFX
2. **Validation** → Service (logique métier)
3. **Persistance** → DAO → SQLite
4. **Mise à jour UI** → ObservableList → TableView

## 🚧 Difficultés Rencontrées

### Problèmes Résolus
- Configuration initiale du classpath Maven pour SQLite
- Gestion des types Java/SQL (LocalDate, boolean)
- Synchronisation entre UI et base de données
- Configuration du plugin JavaFX Maven

### Leçons Apprises
- Importance de l'architecture en couches
- Utilité des patterns de conception (DAO, Service)
- Gestion correcte des ressources JDBC
- Debugging des problèmes de classpath

## 🔮 Améliorations Possibles

### Fonctionnalités
- **Validation avancée** : Contrôles de saisie plus stricts
- **Tri et filtrage** : Colonnes triables dans le TableView
- **Pagination** : Pour de gros volumes de données
- **Historique** : Suivi des modifications
- **Authentification** : Gestion des utilisateurs

### Technique
- **Migration vers FXML** : Séparation UI/logique plus propre
- **Injection de dépendances** : Framework comme Spring
- **Tests unitaires** : JUnit avec mocks
- **Logging** : Framework de logging (SLF4J)
- **Internationalisation** : Support multi-langues

### Performance
- **Indexation** : Optimisation des requêtes SQL
- **Cache** : Mise en cache des données fréquemment accédées
- **Lazy loading** : Chargement à la demande

## 📚 Ressources

- [Documentation JavaFX](https://openjfx.io/)
- [SQLite Documentation](https://www.sqlite.org/docs.html)
- [Maven JavaFX Plugin](https://github.com/openjfx/javafx-maven-plugin)
- [JDBC Tutorial](https://docs.oracle.com/javase/tutorial/jdbc/)

## 🎯 Conclusion

Ce projet démontre une implémentation complète et professionnelle d'une application CRUD avec JavaFX et SQLite. L'architecture choisie garantit la maintenabilité, la testabilité et l'évolutivité du code.

Les patterns utilisés (DAO, Service) et les bonnes pratiques (PreparedStatement, gestion des ressources) en font un excellent exemple de développement Java moderne pour applications desktop.

