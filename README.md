# Application Android — Mini-projet

## Présentation

Cette application Android regroupe trois pages accessibles depuis une barre de navigation en bas de l’écran : une galerie de photos, une calculatrice et un carnet de contacts. Le projet est développé en Kotlin. Les écrans et leurs composants visuels sont décrits dans des fichiers XML.

## Pages de l’application

### 1. Galerie de photos

La page d’accueil affiche trois images : une grande image en haut et deux images côte à côte en dessous. Les images sont placées dans `app/src/main/res/drawable-nodpi/` et l’interface est définie dans `app/src/main/res/layout/activity_photos.xml`.

`PhotosActivity.kt` charge cette mise en page et active l’onglet Photos dans la navigation. Les descriptions des images sont renseignées pour l’accessibilité dans `strings.xml`.

### 2. Calculatrice

La calculatrice permet de saisir deux nombres puis de choisir l’addition, la soustraction, la multiplication ou la division. Le résultat apparaît sur la page et est aussi annoncé par un message temporaire.

- `MainActivity.kt` lit les deux champs, associe chaque bouton à son opération et affiche le résultat. Les entrées invalides sont signalées ; la division par zéro est refusée. Les résultats entiers sont affichés sans partie décimale inutile.
- `activity_calculator_host.xml` place l’interface de calcul au-dessus de la barre de navigation.
- `activity_calculsxml.xml` définit les champs de saisie, les boutons d’opération et la zone de résultat.

### 3. Gestion des contacts (CRUD)

La page Contacts permet d’ajouter, consulter, modifier et supprimer des contacts. Chaque contact comprend un prénom, un nom et un numéro de téléphone. Les données sont conservées localement dans une base SQLite sur l’appareil.

- `CrudActivity.kt` gère le formulaire, le mode modification, les validations, les confirmations de suppression et l’actualisation de la liste.
- `PersonDbHelper.kt` crée et utilise la base `persons.db` : lecture, insertion, mise à jour et suppression.
- `Person.kt` représente un contact ; `PersonInput.kt` nettoie et valide les champs (champs obligatoires, longueur des noms et format du téléphone).
- `PersonAdapter.kt` relie les contacts à la liste et branche les actions Modifier et Supprimer.
- `activity_crud.xml` décrit le formulaire et la liste ; `item_person.xml` décrit une ligne de contact.

La liste est triée par nom puis par prénom. Si aucun contact n’est enregistré, un message l’indique. Le bouton Annuler apparaît pendant la modification pour quitter ce mode sans enregistrer.

## Navigation

La barre du bas est décrite dans `bottom_nav.xml`. `PageNav.kt` relie ses trois onglets aux activités Galerie, Calculatrice et Contacts et met en évidence la page active. Les activités sont déclarées dans `AndroidManifest.xml` ; la galerie est la page de lancement.

## Organisation utile du projet

```text
app/src/main/
├── java/com/example/myapplication/   Code Kotlin des pages et de la base de données
├── res/layout/                       Interfaces XML des pages et des éléments de liste
├── res/drawable-nodpi/               Photos affichées dans la galerie
└── res/values/                       Textes, couleurs et thème de l’application
```

## Captures d’écran

Les captures du résultat sont rangées dans [`screenshots/`](screenshots/) et intégrées ci-dessous. Elles montrent la galerie, les quatre opérations de la calculatrice et les principales actions sur les contacts.

| Capture | Description |
| --- | --- |
| [galerie-photos.jpeg](screenshots/galerie-photos.jpeg) | Galerie avec une grande photo et deux photos en dessous |
| [calculatrice-addition.jpeg](screenshots/calculatrice-addition.jpeg) | Addition (résultat affiché) |
| [calculatrice-soustraction.jpeg](screenshots/calculatrice-soustraction.jpeg) | Soustraction (résultat affiché) |
| [calculatrice-multiplication.jpeg](screenshots/calculatrice-multiplication.jpeg) | Multiplication (résultat affiché) |
| [calculatrice-division.jpeg](screenshots/calculatrice-division.jpeg) | Division (résultat affiché) |
| [contacts-liste.jpeg](screenshots/contacts-liste.jpeg) | Liste de contacts enregistrés |
| [contacts-modification.jpeg](screenshots/contacts-modification.jpeg) | Formulaire rempli en mode modification |
| [contacts-modification-enregistree.jpeg](screenshots/contacts-modification-enregistree.jpeg) | Contact après mise à jour |
| [contacts-ajout.jpeg](screenshots/contacts-ajout.jpeg) | Contact ajouté et visible dans la liste |
| [contacts-confirmation-suppression.jpeg](screenshots/contacts-confirmation-suppression.jpeg) | Fenêtre de confirmation avant suppression |
| [contacts-suppression-effectuee.jpeg](screenshots/contacts-suppression-effectuee.jpeg) | Message confirmant la suppression |

## Configuration du projet

Le module Android se trouve dans `app/`. Le projet utilise Kotlin et Gradle. La configuration actuelle indique un SDK minimum Android 24 et une version cible 36. Ouvrez le projet dans Android Studio, synchronisez Gradle, puis lancez l’application sur un émulateur ou un appareil Android.


