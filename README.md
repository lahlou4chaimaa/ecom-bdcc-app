# Ecom App : Angular, Spring Boot et Keycloak

Petit TP de sécurisation d’une application e-commerce avec Keycloak (OAuth2 / OpenID Connect).

## Fonctionnalités

- Connexion et déconnexion avec Keycloak
- Affichage du nom et du rôle de l’utilisateur connecté
- Liste des produits, réservée au rôle `ADMIN` (contrôle côté backend)
- Envoi automatique du token JWT au backend
- Page Customers (interface simple, sans données pour le moment)

## Technologies

- **Frontend :** Angular 21, Bootstrap, keycloak-angular, keycloak-js
- **Backend :** Java 21, Spring Boot 4, Spring Security (OAuth2 Resource Server), Spring Data JPA, H2
- **Authentification :** Keycloak

## Ports

| Service | Adresse |
|---|---|
| Keycloak | http://localhost:8080 |
| inventory-service | http://localhost:8087 |
| Application Angular | http://localhost:4200 |

## Configuration de Keycloak

1. Créer le realm `chaimaa-bdcc-realm`.
2. Créer le client `ecom-client-ang` :
   - Client authentication : **Off**
   - Standard flow : **activé**
   - Valid redirect URIs : `http://localhost:4200/*`
   - Valid post logout redirect URIs : `http://localhost:4200/*`
   - Web origins : `http://localhost:4200`
3. Créer les rôles realm `ADMIN` et `USER`.
4. Créer un utilisateur, définir son mot de passe et lui attribuer les rôles.

## Lancement

1. Démarrer Keycloak (depuis son dossier) :

   ```bash
   bin\kc.bat start-dev
   ```

2. Démarrer `inventory-service` depuis IntelliJ.

3. Démarrer le frontend :

   ```bash
   cd inventory-service/ecom-app-angular
   npm install
   ng serve
   ```

4. Ouvrir http://localhost:4200, cliquer sur **Login**, puis sur **Products**.

## API

| Méthode | URL | Rôle requis |
|---|---|---|
| GET | `/api/products` | `ADMIN` |
| GET | `/api/products/{id}` | `USER` |

## Remarques

- La session n’est pas restaurée après un rafraîchissement (F5) : il faut cliquer de nouveau sur **Login**.
- La console H2 (http://localhost:8087/h2-console) est ouverte pour le développement uniquement.
