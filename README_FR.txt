GLASSCLOCK — PROJET + CONSTRUCTION AUTOMATIQUE DE L'APK

Ce dossier contient le projet Android et un workflow GitHub Actions.
Après avoir envoyé le CONTENU de ce dossier dans un dépôt GitHub dont la branche s'appelle main,
GitHub construira automatiquement un APK de test installable.

ÉTAPES :
1. Crée un dépôt GitHub (New repository). Tu peux le nommer GlassClock.
2. Décompresse ce ZIP sur ton appareil.
3. Dans le dépôt, choisis Add file > Upload files.
4. Envoie tous les fichiers ET dossiers contenus dans GlassClock_Android_Project
   (notamment le dossier caché .github, qui contient le workflow).
   Ne téléverse pas le ZIP lui-même.
5. Valide avec Commit changes sur la branche main.
6. Ouvre l'onglet Actions du dépôt, puis le travail "Build GlassClock APK".
7. Quand le travail est terminé avec une coche verte, ouvre son exécution.
8. En bas de la page, dans Artifacts, télécharge "GlassClock-APK".
9. Décompresse l'archive téléchargée : elle contient app-debug.apk.
10. Ouvre app-debug.apk sur ton Samsung pour installer l'application.

Le fichier APK debug est signé automatiquement par Android Gradle Plugin et peut être installé
pour tester l'application. Ce n'est pas une publication Google Play.

À SAVOIR :
- Un compte GitHub est nécessaire.
- Le dépôt peut être public ou privé selon les limites GitHub Actions de ton compte.
- Ne publie jamais de mot de passe, clé privée ou information personnelle dans le dépôt.
- La compatibilité avec LockStar dépend de la version de One UI/LockStar et doit être testée.
- Ce projet est une première version minimale ; l'apparence du widget Android peut différer
  de l'illustration de l'horloge en verre.
