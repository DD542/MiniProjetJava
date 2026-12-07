# Application de gestion d'une compagnie aérienne

Application console en Java (programmation orientée objet) pour gérer une compagnie aérienne : avions, vols, personnel, passagers et réservations. Les données sont conservées en mémoire : elles sont perdues à la fermeture du programme.

## Prérequis

- JDK 17 ou plus récent (voir `pom.xml`)
- Maven 3.8 ou plus récent (ou IntelliJ IDEA)

## Installation

```
git clone https://github.com/MWDISEP/ii1102-G7-Menga-Wanda-Dylan.git
cd ii1102-G7-Menga-Wanda-Dylan
```

## Compilation et lancement

```
mvn compile
java -cp target/classes org.example.Main
```

Avec IntelliJ : ouvrir le projet, puis lancer la classe `org.example.Main`.

Au lancement, le menu console propose 22 actions. L'option **22** charge des données de démonstration (2 avions, 2 vols, 3 employés, 1 passager) pour tester rapidement les autres options.

## Structure du projet

- `org.example.modele` : classes du domaine (`Personne`, `Employe`, `Pilote`, `PersonnelCabine`, `Passager`, `Avion`, `Vol`, `Planning`, `Reservation`, `Aeroport`) et énumérations (`EtatVol`, `StatutAvion`, `StatutReservation`).
- `org.example.service` : gestion des collections en mémoire (`GestionAvions`, `GestionVols`, `GestionPersonnes`, `GestionReservations`).
- `org.example.Main` : menu console.

## Diagrammes de classes

Modèle du domaine :

![Diagramme de classes](docs/diagramme-classes.svg)

Services :

![Diagramme des services](docs/diagramme-services.svg)

## Membres du groupe

- Menga Wanda (GitHub : MWDISEP), seul membre. Le projet est réalisé en individuel.

## Répartition du travail

Projet réalisé seul (Menga Wanda).

- **[Humain]** : écrit par moi, sans génération de code par l'IA : hiérarchie `Personne`/`Employe`/`Pilote`/`PersonnelCabine`/`Passager`, `Passager.reserverVol`, `affecterEquipage`, `Avion` (planning et disponibilité), `Planning`, `modifierVol`, `listerPassagers`.
- **[IA autorisée]** : générée avec Claude (chat), relue et fusionnée par moi : `GestionReservations`, `GestionVols` (+ `Vol.annuler`), `Vol.affecterAvion`, `GestionAvions`, `GestionPersonnes`, menu console, diagrammes.

Chaque contribution de l'IA est dans un commit séparé avec `Assisted-by: Claude`, dans une PR étiquetée `ia`, avec au moins un commentaire de relecture argumenté.

## Utilisation de l'IA

Voir [JOURNAL_IA.md](JOURNAL_IA.md) : demandes faites à l'IA, ce qui a été gardé, corrigé ou rejeté, et pourquoi.

## Avancement (v1.0)

Fonctionnalités réalisées :
- gestion des avions : ajout, liste, changement de statut, vérification de disponibilité ;
- gestion des vols : ajout, liste, infos, modification, annulation, affectation d'un avion et d'un équipage, planning d'une journée, liste des passagers ;
- gestion des personnes : passagers, pilotes, personnel de cabine, rôle d'un employé ;
- réservations : réserver, confirmer, annuler, consulter.

Non terminé, par manque de temps :
- tests unitaires JUnit et intégration continue ;
- statistiques et rapports (issue #15).

Limites connues :
- les setters de dates et de prix de `Vol` ne vérifient pas l'état du vol (seule `modifierVol` le fait) ;
- le menu ne propose pas toutes les suppressions ;
- les données sont en mémoire uniquement.