# Zwei-Spieler-Punktezähler (mit Sabotage-Modus) 🎮👥

Meine dritte Android-App! 
Dieses Projekt baut auf den Grundlagen meiner ersten Klicker-App auf.
Sie führt aber ein interaktives Zwei-Spieler-System, dynamische Spiel-Logik und ein separates Einstellungsmenü ein.

Direkt zum Code 👉 https://github.com/LukaVogt/Clicker-App_Remake/blob/master/app/src/main/java/com/luka/punktecounter/MainActivity.kt

## 🚀 Was das Projekt kann:
* **Duell-Modus:** Zwei Spieler können unabhängig voneinander ihre Punkte per Knopfdruck hochzählen (Rot vs. Blau).
* **Sabotage ("Manipulieren"):** Ein genialer Gameplay-Twist! Spieler können dem Gegner Punkte abziehen, solange dieser mindestens 1 Punkt hat (verhindert Minuspunkte).
* **Live-Leaderboard:** Die App vergleicht die Spielstände in Echtzeit und zeigt dynamisch an, wer gerade führt ("Spieler 1 führt!", "Spieler 2 führt!" oder "Gleichstand").
* **Settings-Screen & Multiplikator:** Ein zweiter Screen, auf dem man einen "2X"-Multiplikator aktivieren kann. Die Buttons ändern dabei dynamisch ihre Farbe (Grau/Grün), um den Status anzuzeigen.

## 🧠 Gelerntes & Konzepte:
* **Reaktive Logik (Derived State):** Berechnen von Texten (`leadingPlayer`) direkt auf Basis von veränderlichen State-Variablen, sodass sich die Anzeige bei jedem Klick automatisch anpasst.
* **Mehrseitige Navigation:** Erstmalige Nutzung eines `when(currentScreen)`-Systems, um sauber zwischen dem Hauptspiel und den Einstellungen hin- und herzuwechseln.
* **Komplexe UI-Verschachtelung:** Kombinieren von `Column` (untereinander) und mehreren `Row`-Elementen (nebeneinander), um ein sauberes, symmetrisches Spielfeld für zwei Spieler zu bauen.
* **Dynamisches Color-Styling:** Ändern von Button-Farben (`buttonColor`) basierend auf einem Boolean-Zustand (`isGreen`), um dem Nutzer visuelles Feedback zu geben.
