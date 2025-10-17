# G-nie_Logiciel_TP_Git_ISIS
Repo git pour TP génie Logiciel

## Description
Ce projet est un exemple de base pour les travaux pratiques de génie logiciel. Il contient une classe Calculator simple avec des tests unitaires pour démontrer les bonnes pratiques de développement Java.

## Structure du projet
```
.
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── isis
│   │               └── tp
│   │                   └── Calculator.java
│   └── test
│       └── java
│           └── com
│               └── isis
│                   └── tp
│                       └── CalculatorTest.java
├── pom.xml
└── README.md
```

## Prérequis
- Java 11 ou supérieur
- Maven 3.6 ou supérieur

## Compilation
Pour compiler le projet, exécutez :
```bash
mvn compile
```

## Exécution des tests
Pour exécuter les tests unitaires :
```bash
mvn test
```

## Construction du JAR
Pour construire le fichier JAR :
```bash
mvn package
```

## Nettoyage
Pour nettoyer les fichiers compilés :
```bash
mvn clean
```
