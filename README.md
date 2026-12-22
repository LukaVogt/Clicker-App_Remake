# Zwei-Spieler-Punktezähler

Meine dritte Android-App. Mit diesem Projekt wollte ich üben, die Punktestände von zwei Spielern zu verwalten und zwischen dem Spiel und den Einstellungen zu wechseln.

## Was die App kann

- Beide Spieler können ihre Punkte hochzählen.
- Mit „Manipulieren“ kann man dem anderen Spieler Punkte abziehen.
- Die App zeigt an, wer gerade führt oder ob Gleichstand ist.
- Mit „Reset“ werden beide Punktestände auf null gesetzt.
- In den Einstellungen kann ein 2×-Multiplikator eingeschaltet werden.

Im 2×-Modus zählen sowohl das Hochzählen als auch „Manipulieren“ doppelt. Hat ein Spieler nur einen Punkt, kann sein Punktestand dadurch auf −1 sinken.

## Was ich dabei geübt habe

- Zustände mit `remember` und `mutableStateOf` speichern
- Die Anzeige aktualisieren, wenn sich die Punktestände ändern
- Mit `when` zwischen Spiel und Einstellungen wechseln
- Den Multiplikator und die Button-Farbe abhängig vom Zustand ändern

## KI-Unterstützung

Für den 2×-Schalter in den Einstellungen habe ich KI-Unterstützung genutzt.

## Technologien

- Kotlin
- Jetpack Compose
- Android Studio

[Zum Einstiegspunkt im Code](https://github.com/LukaVogt/Clicker-App_Remake/blob/master/app/src/main/java/com/luka/punktecounter/MainActivity.kt)
