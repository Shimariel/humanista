# App-Handbuch (für Nicht-Techniker:innen)

## App starten

1. [Android Studio](https://developer.android.com/studio) installieren (kostenlos, ca. 3 GB).
2. Studio öffnen → **File → New → Project from Version Control** → Repo-URL
   `https://github.com/Shimariel/humanista` → Clone.
3. Warten, bis unten rechts „Gradle sync finished" steht (beim ersten Mal mehrere Minuten,
   es werden Bausteine heruntergeladen).
4. Oben auf den grünen **Run**-Pfeil. Es startet ein Emulator, und Humanista öffnet sich.

## Was du im MVP sehen und tun kannst

- **Aufgabenbrett:** 6 Beispiel-Aufgaben (Demo-Daten, noch kein Server). Kategorien filtern.
- **Aufgabe antippen:** Details sehen, „Hilfe zusagen", „erledigt melden", bestätigen.
- **Aufgabe erstellen:** über den grünen **+**-Button — Titel, Beschreibung, Kategorie, Punkte.
- **Mein Konto:** Punkte-Konto und Hilfe-Verlauf. Punkte entstehen erst durch Bestätigung.

## Warum „Demo-Daten"?

Der MVP ist bewusst ohne Server gebaut: Die App läuft komplett auf dem Gerät, braucht
**keine Internet-Berechtigung** und sendet nichts. Wenn die Abläufe für dich stimmig sind,
wird dieses Demo-Repository (siehe `data/DemoRepository.kt`) 1:1 durch eine
Firebase-Anbindung ersetzt — gleiche Abläufe, dann aber echt zwischen mehreren Handys.

## Code-Karte

| Datei | Inhalt |
| --- | --- |
| `data/DemoRepository.kt` | Datenmodell + alle Regeln (Zusagen, Bestätigung, Punkte) |
| `ui/TaskListScreen.kt` | Aufgabenbrett mit Filter |
| `ui/TaskDetailScreen.kt` | Detailansicht mit den Zusagen-/Bestätigungs-Buttons |
| `ui/CreateTaskScreen.kt` | Formular für neue Aufgaben |
| `ui/AccountScreen.kt` | Punkte-Konto |
| `MainActivity.kt` | Navigation zwischen den Screens |
