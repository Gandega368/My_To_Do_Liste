# 📝 To-Do List - Application Java

Une application de gestion de tâches (To-Do List) développée en Java avec deux interfaces : console et graphique (JavaFX).

## 📋 Description

Cette application permet de gérer une liste de tâches avec les fonctionnalités suivantes :
-  Ajouter de nouvelles tâches
-  Afficher toutes les tâches
-  Marquer les tâches comme complétées/non complétées
-  Supprimer les tâches complétées
-  Persistance des données via PostgreSQL

##  Architecture

Le projet suit une architecture MVC (Modèle-Vue-Contrôleur) :

```
To_Do_List/
├── src/
│   ├── Main.java              # Interface console
│   ├── MainApp.java           # Interface graphique (JavaFX)
│   ├── model/
│   │   └── Task.java          # Modèle de données Task
│   ├── controller/
│   │   └── TaskManager.java   # Logique métier
│   └── dao/
│       └── TaskDAO.java       # Accès aux données (PostgreSQL)
├── lib/
│   └── postgresql-42.7.6.jar  # Driver PostgreSQL
└── run.bat                    # Script de compilation/exécution
```

##  Technologies utilisées

- **Java** : Langage de programmation principal
- **JavaFX 21** : Interface graphique
- **PostgreSQL** : Base de données
- **JDBC** : Connectivité à la base de données (postgresql-42.7.6.jar)

##  Prérequis

Avant de lancer l'application, assurez-vous d'avoir installé :

1. **JDK 11 ou supérieur**
2. **PostgreSQL** (serveur de base de données)
3. **JavaFX SDK 21** (pour l'interface graphique)
   - Téléchargeable depuis : [https://openjfx.io/](https://openjfx.io/)
   - Par défaut, le projet attend JavaFX dans : `C:\Program Files\javafx-sdk-21\javafx-sdk-21.0.7\lib`

## Configuration de la base de données

1. Créez une base de données PostgreSQL pour l'application
2. Configurez les paramètres de connexion dans `TaskDAO.java` :
   - URL de la base de données
   - Nom d'utilisateur
   - Mot de passe

3. Créez la table nécessaire :
```sql
CREATE TABLE tasks (
    id SERIAL PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    is_done BOOLEAN DEFAULT FALSE
);
```

##  Compilation et exécution

### Option 1 : Utiliser le script run.bat (Windows)

Le script `run.bat` offre trois options :
1. **Compiler uniquement**
2. **Exécuter uniquement**
3. **Compiler ET exécuter**

Lancez simplement :
```batch
run.bat
```

### Option 2 : Compilation manuelle

#### Interface Console (Main.java)

**Compilation :**
```batch
javac -cp "lib/postgresql-42.7.6.jar" -d bin src\dao\*.java src\model\*.java src\controller\*.java src\Main.java
```

**Exécution :**
```batch
java -cp "bin;lib\postgresql-42.7.6.jar" Main
```

#### Interface Graphique (MainApp.java)

**Compilation :**
```batch
javac --module-path "C:\Program Files\javafx-sdk-21\javafx-sdk-21.0.7\lib" --add-modules javafx.controls -cp "lib/postgresql-42.7.6.jar" -d out src\MainApp.java src\controller\TaskManager.java src\dao\TaskDAO.java src\model\Task.java
```

**Exécution :**
```batch
java --module-path "C:\Program Files\javafx-sdk-21\javafx-sdk-21.0.7\lib" --add-modules javafx.controls -cp "out;lib/postgresql-42.7.6.jar" MainApp
```

##  Utilisation

### Interface Console

Au lancement, un menu s'affiche avec les options suivantes :
```
=== TO-DO LIST ===
1. Ajouter une tâche
2. Supprimer une tâche
3. Afficher les tâches
```

### Interface Graphique

L'interface JavaFX offre une expérience utilisateur plus visuelle avec :
- Un champ de saisie pour ajouter des tâches
- Un bouton pour afficher toutes les tâches

##  Structure du modèle Task

La classe `Task` possède les attributs suivants :
- `id` : Identifiant unique de la tâche
- `description` : Description de la tâche
- `isDone` : État de completion (complétée ou non)

##  Fonctionnalités du TaskManager

Le `TaskManager` fournit les méthodes suivantes :
- `addTask(String description)` : Ajoute une nouvelle tâche
- `getTasks()` : Récupère toutes les tâches
- `toggleTaskDone(Task task)` : Change l'état d'une tâche
- `removeCompletedTasks()` : Supprime les tâches complétées

## Notes

- Le projet utilise le driver PostgreSQL version 42.7.6
- Les chemins JavaFX peuvent nécessiter une adaptation selon votre installation
- Assurez-vous que votre base de données PostgreSQL est démarrée avant de lancer l'application

##  Auteur

Demba Gandega

##  Date

Projet créé en juin 2025
