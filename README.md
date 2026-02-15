# Projet Spring Batch

## Description
Application de traitement par lots (batch) utilisant Spring Batch pour automatiser des tâches récurrentes sur de gros volumes de données.

## Qu'est-ce qu'un Batch ?
Un batch est un traitement programmé qui s'exécute de manière automatique pour :
- Lire des données (fichiers, base de données)
- Les transformer selon une logique métier
- Les écrire dans une destination (BDD, fichier, API)

## Cas d'usage typiques
- Import massif de données depuis des fichiers CSV/Excel
- Génération de rapports périodiques
- Migration de données entre systèmes
- Nettoyage et archivage de données
- Traitements nocturnes lourds

## Architecture Spring Batch
- **Job** : Tâche complète à exécuter
- **Step** : Étape d'un job (lecture → traitement → écriture)
- **Reader** : Lit les données sources
- **Processor** : Transforme les données
- **Writer** : Écrit les résultats

## Fonctionnalités
- Exécution manuelle des jobs
- Gestion automatique des métadonnées (historique, statuts)
- Reprise sur erreur
- Traçabilité complète des exécutions