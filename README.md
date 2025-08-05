# Projet SOAP Spring Boot - Gestion des Classes et Secteurs

Application Spring Boot exposant des services web SOAP pour la gestion des classes académiques et des secteurs. Le projet utilise JAXB pour la génération automatique des modèles à partir de schémas XSD et JPA/Hibernate pour la persistance en base de données MySQL.

## Table des matières

- [Services disponibles](#services-disponibles)
- [Technologies utilisées](#technologies-utilisées)
- [Démarrage](#démarrage)
- [Génération automatique des modèles](#génération-automatique-des-modèles)
- [Gestion des erreurs](#gestion-des-erreurs)

## Services disponibles

### Services Secteurs

- **GetSector** : Récupération d'un secteur par ID
- **CreateSector** : Création d'un nouveau secteur
- **GetAllSectors** : Liste de tous les secteurs

![Création d'un secteur](docs/images/create-sector.png)

![Récupération de tous les secteurs](docs/images/get-all-sector.png)

### Services Classes

- **GetClasse** : Récupération d'une classe par ID
- **CreateClasse** : Création d'une nouvelle classe
- **GetAllClasses** : Liste de toutes les classes

![Création d'une classe](docs/images/create-classe.png)

## Technologies utilisées

| Technologie             | Version | Usage                   |
| ----------------------- | ------- | ----------------------- |
| **Java**                | 17      | Langage principal       |
| **Spring Boot**         | 3.4.6   | Framework web           |
| **Spring Web Services** | -       | Services web SOAP       |
| **Maven** (wrapper)     | 3.9     | Gestion des dépendances |
| **MySQL**               | 8.0     | Base de données         |
| **Spring Data JPA**     | -       | ORM / Persistance       |
| **JAXB2**               | 3.1.0   | Génération XML/Java     |
| **Lombok**              | -       | Annotations             |
| **Docker**              | -       | Conteneurisation BDD    |

> Pour plus d'informations sur les dépendances, consultez le fichier `pom.xml`.

## Démarrage

### Prérequis

- Java 17
- Maven 3.9
- Docker et Docker Compose (pour la base de données)

### Installation

1. **Démarrage de la base de données**

   ```bash
   docker-compose up -d
   ```

2. **Compilation et exécution**

```bash
mvn clean compile
mvn spring-boot:run
```

### Accès aux services

- **Application SOAP** : http://localhost:8080/soapWS
- **WSDL Secteurs** : http://localhost:8080/soapWS/sectors.wsdl
- **WSDL Classes** : http://localhost:8080/soapWS/classes.wsdl
- **phpMyAdmin** : http://localhost:81
  - **Utilisateur** : `admin`
  - **Mot de passe** : `passer`
- **Base de données** : `exam_db`

## Génération automatique des modèles

Le projet utilise le plugin `jaxb2-maven-plugin` pour générer automatiquement les classes Java à partir des schémas XSD :

- **Schémas source** : `src/main/resources/schema/`
  - `classes.xsd` - Définition des structures pour les classes
  - `sectors.xsd` - Définition des structures pour les secteurs
- **Classes générées** : `target/generated-sources/jaxb/com/lamine/soap/models/`

## Gestion des erreurs

Le projet implémente une gestion centralisée des erreurs SOAP avec :

- `DetailSoapFaultDefinitionExceptionResolver` pour les fautes SOAP personnalisées
- Mapping des exceptions métier vers les codes d'erreur SOAP appropriés
- Gestion des erreurs de validation et des ressources non trouvées

### Exemples de gestion d'erreurs

![Erreur : secteur non existant](docs/images/get-not-existe-sector.png)

![Erreur : création classe avec secteur inexistant](docs/images/create-classe-with-not-exist-sector.png)
