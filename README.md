# SGE - Système de Gestion des Étudiants

## Description du projet

Ce projet est une application Spring Boot permettant la gestion des étudiants, des notes et des bulletins universitaires.

L’application permet :

- la gestion des étudiants
- la gestion des notes
- le calcul automatique des moyennes
- la génération des bulletins
- la gestion des rôles USER et ADMIN
- la sécurisation avec Spring Security et JWT
- l’affichage des bulletins avec Thymeleaf

---

# Prérequis

Avant de lancer le projet, il faut installer :

- Java 25
- PostgreSQL
- Maven
- IntelliJ IDEA

---

# Configuration de la base de données

## 1. Créer la base PostgreSQL

Exécuter :

```sql
CREATE DATABASE sge_db;
```

---

## 2. Configurer application.properties

Modifier le fichier :

```text
src/main/resources/application.properties
```

Ajouter :

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sge
spring.datasource.username=postgres
spring.datasource.password=postgres
```

---

# Lancement du projet

Exécuter :

```bash
mvn spring-boot:run
```
# Technologies utilisées

- Java 17
- Spring Boot
- Spring Security
- JWT
- Thymeleaf
- PostgreSQL
- Maven
- HTML / CSS
- Postman
# Les Captures d’écran
# Pour ADMIN:

## Login ADMIN

![Login ADMIN.png](screenshots/Login%20ADMIN.png)

---
#### L’administrateur peut accéder à toutes les fonctionnalités de gestion de l’application par exemple il peut:
## ADMIN ajoute un Etudiant par exemple il peut:
![ajouter etudiant .png](screenshots/ajouter%20etudiant%20.png)
___
## ADMIN supprime un Etudiant
![supprimer etudiant.png](screenshots/supprimer%20etudiant.png)
___
## ADMIN ajoute un module
![Ajouter module (ADMIN).png](screenshots/Ajouter%20module%20%28ADMIN%29.png)
___
## ADMIN supprime un module
![Supprimer module.png](screenshots/Supprimer%20module.png)
## ADMIN ajoute une filière
![Ajouter filière (ADMIN).png](screenshots/Ajouter%20fili%C3%A8re%20%28ADMIN%29.png)
___
## ADMIN supprime une filière
![Supprimer filiere.png](screenshots/Supprimer%20filiere.png)
## ADMIN ajout une note
![Ajouter note.png](screenshots/Ajouter%20note.png)
___
## Liste des bulletins et bouton d’ajout de note
![Liste des Bulletins-admin.png](screenshots/Liste%20des%20Bulletins-admin.png)
## Détail d’un bulletin
![BULLETIN DE NOTES-1_admin.png](screenshots/BULLETIN%20DE%20NOTES-1_admin.png)
![BULLETIN DE NOTES-2_admin.png](screenshots/BULLETIN%20DE%20NOTES-2_admin.png)
# Pour USER:
## Login USER
![Login USER.png](screenshots/Login%20USER.png)
___
#### Un utilisateur USER possède uniquement des droits de consultation.
## user consulter les étudiants
___
![user consulte la liste des étudiants.png](screenshots/user%20consulte%20la%20liste%20des%20%C3%A9tudiants.png)
## user consulter les notes
![user consulte les notes.png](screenshots/user%20consulte%20les%20notes.png)
___
## Interdiction d’ajout d’une note
Cette capture montre qu’un utilisateur USER ne possède pas les droits nécessaires pour effectuer des opérations de modification. L’application retourne une erreur 403 Forbidden afin de protéger les données sensibles.
![USER interdit d’ajouter note.png](screenshots/USER%20interdit%20d%E2%80%99ajouter%20note.png)
___
## Consultation des bulletins
![Liste des Bulletins.png](screenshots/Liste%20des%20Bulletins.png)
___
## Détail d’un bulletin 
![BULLETIN DE NOTES-1.png](screenshots/BULLETIN%20DE%20NOTES-1.png)
![BULLETIN DE NOTES-2.png](screenshots/BULLETIN%20DE%20NOTES-2.png)
# Conclusion

Ce projet a permis de mettre en pratique :

- l’architecture en couches avec Spring Boot
- la sécurisation avec Spring Security et JWT
- la gestion des rôles USER et ADMIN
- la manipulation des bases de données PostgreSQL
- le développement d’interfaces Thymeleaf
- la génération dynamique des bulletins universitaires