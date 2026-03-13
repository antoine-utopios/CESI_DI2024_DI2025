# Exercice Java Spring Boot — Tests, Couverture de Code & Rapports

> **Niveau :** Intermédiaire  
> **Durée estimée :** 3 à 5 heures  
> **Technologies :** Spring Boot 3, H2 (In-Memory), JUnit 5, Mockito, JaCoCo, Surefire

---

## Objectifs pédagogiques

À l'issue de cet exercice, vous serez capable de :

- Concevoir une API REST avec le **Repository Pattern**
- Valider des données entrantes via des **DTOs annotés**
- Écrire des **tests unitaires** et des **tests d'intégration**
- Mesurer la **couverture du code** avec JaCoCo
- Générer des **rapports de tests** avec Maven Surefire

---

## Contexte

Vous développez une API de gestion de **livres** pour une bibliothèque. L'API doit permettre de créer, lire, mettre à jour et supprimer des livres. Elle repose sur une base de données **H2 en mémoire**, ce qui simplifie la configuration et les tests.

---

## Structure du projet attendue

```
bibliotheque/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/bibliotheque/
    │   │   ├── BibliothequeApplication.java
    │   │   ├── controller/
    │   │   │   └── LivreController.java
    │   │   ├── dto/
    │   │   │   ├── LivreRequestDTO.java
    │   │   │   └── LivreResponseDTO.java
    │   │   ├── entity/
    │   │   │   └── Livre.java
    │   │   ├── exception/
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── LivreNotFoundException.java
    │   │   ├── mapper/
    │   │   │   └── LivreMapper.java
    │   │   ├── repository/
    │   │   │   └── LivreRepository.java
    │   │   └── service/
    │   │       ├── LivreService.java
    │   │       └── LivreServiceImpl.java
    │   └── resources/
    │       ├── application.properties
    │       └── data.sql
    └── test/
        ├── java/com/bibliotheque/
        │   ├── controller/
        │   │   └── LivreControllerTest.java
        │   ├── integration/
        │   │   └── LivreIntegrationTest.java
        │   ├── repository/
        │   │   └── LivreRepositoryTest.java
        │   └── service/
        │       └── LivreServiceTest.java
        └── resources/
            └── application-test.properties
```