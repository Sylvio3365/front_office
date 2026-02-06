# TP1 FrontOffice

Projet Spring Boot qui consomme l'API du BackOffice et affiche les réservations.

## Démarrage

```bash
mvn clean install
mvn spring-boot:run
```

L'application démarre sur http://localhost:8080/frontoffice/reservations

## Structure

- `ReservationController.java` : Contrôleur unique qui appelle l'API du backoffice
- `reservations.html` : Page unique qui affiche les réservations dans un tableau
