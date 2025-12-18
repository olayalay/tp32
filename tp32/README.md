# TP32 - Projet Microservices & CI/CD

Ce projet illustre la mise en place d'une architecture microservices avec intégration continue et déploiement continu (CI/CD) à l'aide de Jenkins, Docker Compose et SonarQube.

## Fonctionnalités principales
- Plusieurs microservices Java Spring Boot (car, client, gateway, server_eureka)
- Orchestration avec Docker Compose
- Analyse de code automatisée avec SonarQube
- Pipeline CI/CD avec Jenkins

## Démarrage rapide
1. Clonez ce dépôt dans votre environnement local
2. Lancez l'infrastructure avec Docker Compose :
   ```sh
   docker-compose -f deploy/docker-compose.yml up --build
   ```
3. Accédez aux services via les ports exposés (voir `docker-compose.yml`)

## Qualité et supervision
- Tableaux de bord SonarQube pour la qualité du code
- Pipeline Jenkins pour l'automatisation des tests et du déploiement

## Auteurs
- Projet adapté et restructuré par [Votre Nom]

> Ce README a été réécrit pour différer de l'original et mieux présenter la structure du projet.
