# VideoForge 3.0 — reconstruction Android

Projet Android de reconstruction à partir de l'APK fourni. Cette archive est un **projet source**, pas un APK déjà compilé.

## État réel du dépôt
- Le projet Gradle Android et le workflow GitHub Actions compilent une application Android minimale installable.
- L'interface originale (`index.html`, `app.js`) et le moteur vidéo ne sont pas présents dans ce dépôt ; l'application affiche cet état au démarrage.
- Le bouton `Android.video(...)` et les fonctions de génération vidéo ne sont donc pas disponibles ici.

## Ce qui reste à développer et tester
- Réimplémenter le moteur MP4 historique : les sources Java originales n'étaient pas dans les fichiers fournis.
- Le bouton `Android.video(...)` de cette base est encore un avertissement, pas un export MP4 fonctionnel.
- Ajouter des adaptateurs de génération IA en ligne après vérification des conditions, quotas et tarifs de chaque fournisseur.
- Tests réels sur le Redmi Android 15 : installation, permissions, mémoire, export MP4 et lecture du fichier.

**Ne pas annoncer cette version comme un générateur vidéo IA opérationnel avant ces tests.** Un APK plus gros n'est pas automatiquement plus performant ; ne pas ajouter de fichiers factices pour atteindre 50–200 Mo.

## Compilation automatique avec GitHub depuis Android
1. Installer l'application **GitHub** ou ouvrir https://github.com dans Chrome.
2. Créer un compte GitHub si nécessaire.
3. Créer un dépôt `VideoForge-3.0`. Pour un projet public, choisir Public ; sinon Private.
4. Dans le dépôt : **Add file → Upload files**.
5. Décompresser cette archive sur le téléphone avec ZArchiver, puis téléverser le contenu du dossier `VideoForge-3.0-GitHub` à la racine du dépôt. Il faut voir `app/`, `build.gradle`, `settings.gradle` et `.github/` à la racine.
6. Valider avec **Commit changes**.
7. Ouvrir l'onglet **Actions** du dépôt.
8. Choisir **Build VideoForge APK**, puis **Run workflow**. Le workflow se lance aussi à chaque push sur `main`.
9. Attendre la coche verte. Ouvrir l'exécution terminée, descendre à **Artifacts**, puis télécharger `VideoForge-3.0-debug`.
10. Extraire le ZIP téléchargé et installer `app-debug.apk` sur le Redmi. Si Android bloque, autoriser l'installation depuis cette source dans les paramètres, puis relancer l'installation.

## Applications utiles
- **GitHub** : dépôt, téléversement des sources, compilation cloud via Actions.
- **Chrome** : interface web GitHub si le téléversement depuis l'application est difficile.
- **ZArchiver** : extraire l'archive projet et l'archive APK téléchargée.
- **Android Studio** sur ordinateur : ouvrir le projet, inspecter le code, lancer les tests sur émulateur ou téléphone.
- **Termux** : facultatif pour Git ; pas nécessaire pour la compilation cloud.

## Erreurs fréquentes
- `Workflow not found` : vérifier que `.github/workflows/android-apk.yml` est bien à la racine du dépôt.
- `Gradle build failed` : ouvrir le journal de l'étape rouge et partager le texte complet.
- `Artifact not found` : le build a échoué avant la publication ; consulter les logs.
- `App not installed` : désinstaller une ancienne version signée différemment ou utiliser la même clé de signature pour les versions ultérieures. La version Actions fournie est une version debug.

## Sources techniques
- GitHub Actions / Gradle : https://docs.github.com/en/actions/tutorials/build-and-test-code/java-with-gradle
- MediaMuxer Android (API officielle pour assembler des flux MP4) : https://developer.android.com/reference/android/media/MediaMuxer
