# Humanista

Nachbarschaftshilfe-App: Menschen übernehmen leicht erreichbare Aufgaben füreinander
(Einkaufen, Reparaturen, Begleitung, Fahrten) und verdienen dafür **Punkte ohne Geldwert**.
Organisationen (Vereine, Sozialstationen, Kommunen) können Aufgaben veröffentlichen und
Helfer:innen koordinieren.

## Leitprinzipien

- **Punkte ohne Geldwert** — rechtlich bewusst keine Währung, kein Zahlungsverkehr in der App
- **Bestätigung statt Vertrauensvorschuss** — Punkte gibt es erst, wenn die anfragende Person die Hilfe bestätigt
- **Transparent** — Regeln offen im `docs/`-Ordner, Missbrauch meldbar
- **Datensparsam** — die App sammelt nur, was der Betrieb braucht

## Phasen

1. **MVP** — Android-App: Konten, Aufgabenbrett, Punkte-Konto (dieser Stand)
2. **Organisationen** — Org-Konten mit Abo, Sponsoren-Sachprämien
3. **Humanitäre Projekte** — Spendenmodul über lizenzierten Zahlungsdienstleister, 100 % Durchreichung

## Aufsetzen

In [Android Studio](https://developer.android.com/studio) öffnen (File → New → Project from
Version Control), Gradle-Sync abwarten, Run. Details in `app/README_APP.md`.

## Dokumente

- `docs/KONZEPT.md` — Punkte-Regelwerk, Trust-System, Rollen
- `docs/DATENSCHUTZ_VORLAGE.md` — Ausgangspunkt für die Datenschutzerklärung (rechtlich prüfen!)
- `docs/IMPRESSUM_VORLAGE.md` — Ausgangspunkt fürs Impressum (rechtlich prüfen!)
