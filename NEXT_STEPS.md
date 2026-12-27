# Feuille de route obligatoire avant VideoForge 3.0 final

1. Réimplémenter le pipeline local MP4 avec MediaCodec + MediaMuxer ou une bibliothèque maintenue et compatible Android.
2. Importer plusieurs photos/vidéos avec le Storage Access Framework.
3. Ajouter timeline, durée par scène, transitions, piste audio et sous-titres.
4. Ajouter file d'attente de rendu, progression, annulation et reprise après interruption.
5. Ajouter des adaptateurs cloud indépendants ; ne jamais intégrer de clés API privées dans l'APK.
6. Tester sur le Redmi cible en 720p puis 1080p, mesurer RAM, température, durée et taille des MP4.
7. Publier une release signée avec une clé neuve conservée hors du dépôt GitHub.

Critère d'acceptation : créer une vidéo MP4 de 10 secondes à partir de photos importées, la lire dans le téléphone, puis la partager. Sans ce test réussi, le moteur vidéo n'est pas considéré fonctionnel.
