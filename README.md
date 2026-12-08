# ⌚ Montre connectée (Java Swing)

Simulation d'une **montre connectée personnalisable** avec une interface graphique en Java Swing.
Projet réalisé en binôme dans le cadre d'une SAE (Situation d'Apprentissage et d'Évaluation) en Licence Informatique à l'UPJV.

## Fonctionnalités

- Affichage de l'heure (heure de l'ordinateur ou heure fixée à la main)
- Widgets à afficher ou masquer : date, secondes, batterie, rythme cardiaque, altitude
- Déplacement de chaque widget sur le cadran (coordonnées x / y)
- Choix des couleurs, des tailles et d'une image de fond
- Sauvegarde et chargement de la configuration dans un fichier `.properties`

## Technologies

- Java (Swing, Java 2D)
- Programmation orientée objet : une interface `Affichage` implémentée par chaque widget

## Structure

| Fichier | Rôle |
|---|---|
| `Main.java` | Point d'entrée du programme |
| `FenetrePrincipale.java` | Fenêtre principale (montre + panneau de contrôle) |
| `MontrePanel.java` | Dessin de la montre et des widgets |
| `PanelDeControle.java` | Panneau de réglages |
| `ConfigurationMontre.java` | Paramètres de la montre, sauvegarde / chargement |
| `Affichage.java` | Interface commune à tous les widgets |
| `Date.java`, `SecondeNum.java`, `Batterie.java`, `RythmeCardiaque.java`, `Altitudes.java` | Les widgets |

## Lancer le projet

Il faut Java 17 ou plus récent.

```bash
javac -encoding UTF-8 *.java
java Main
```

## Auteurs

- Ayoub INSSI
- Melissa (binôme)

L3 Informatique, UPJV
