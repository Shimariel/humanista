# Humanista — Konzept (Arbeitsstand MVP)

## 1. Punkte-Regelwerk

**Grundprinzip:** Punkte sind ein Dankeschön-Zähler. Sie haben **keinen Geldwert**, sind
**nicht übertragbar** und **nicht kaufbar**. Das ist eine bewusste rechtliche Entscheidung:
kein Zahlungsverkehr, keine Währung, keine Lizenzpflichten.

### Vergeben werden Punkte für
| Leistung | Punkte-Richtwert |
| --- | --- |
| Kleine Hilfe (unter 15 Min) | 8–12 |
| Normale Hilfe (15–60 Min, z. B. Einkauf) | 15–25 |
| Große Hilfe (über 1 Stunde, z. B. Begleitung, Aufbau) | 25–40 |

Faustregel in der App: **Zeitaufwand in Minuten ÷ 2**, gerundet. Die anfragende Person
schlägt die Punkte beim Erstellen vor.

### Bedingungen
1. Punkte werden **erst bei Bestätigung** durch die anfragende Person gutgeschrieben.
2. Wer eine Aufgabe angenommen hat, kann seine Zusage zurückziehen, solange die Aufgabe
   nicht als erledigt gemeldet ist — ohne Punkteverlust, aber mit Hinweis.
3. Wer erledigt meldet, ohne erledigt zu haben, verliert bei Bestätigungsverweigerung
   die Zuteilung; wiederholte Fälle führen zur Sperrung (siehe Trust-System).
4. Punkte verfallen nicht. Es gibt kein „Punkte-Verlust-System" — Bestrafung über Punkte
   würde das Vertrauensklima vergiften.

### Spätere Einlösung (Phase 2)
- **Anerkennung:** Abzeichen und Stufen (z. B. 50 / 200 / 1000 Punkte) — rein symbolisch.
- **Sachprämien:** Sponsoren stellen Güter zur Verfügung (Gutschein fürs Kino des Stadtteils,
  Sammelmappe, Pflanzen). Punkte tauschen hier gegen konkrete Sachen — der Sponsor spendet,
  es fließt kein Geld durch die App.

## 2. Trust-System

- **Bestätigungsprinzip:** Keine Punkte ohne Rückmeldung der anfragenden Person.
- **Dankes-Sterne:** Nach Abschluss kann die anfragende Person 1–5 Sterne vergeben
  (im MVP noch nicht eingebaut, in Phase 1.1 vorgesehen).
- **Melden:** Jede Aufgabe ist mit einem Melden-Button erreichbar; Meldungen landen bei
  der Moderation.
- **Moderation:** Solange die Community klein ist, moderiert das Kernteam manuell.
  Ab einer gewissen Größe: Moderations-Richtlinien-Team mit dokumentierten Entscheidungen.
- **Verifizierung (Phase 2):** Organisationen werden einzeln geprüft und gekennzeichnet;
  für Privatpersonen ist Verifizierung optional (E-Mail-Bestätigung reicht im MVP).

## 3. Rollen

| Rolle | Kann |
| --- | --- |
| Helfer:in | Aufgaben ansehen, zusagen, erledigen, Punkte sammeln |
| Anfragende:r | Aufgaben erstellen, bestätigen, bewerten, melden |
| Organisation | Wie Anfragende:r, zusätzlich: mehrere Verwalter:innen, Aufgaben im Namen der Organisation, Kennzeichnung als geprüft |
| Moderation | Meldungen prüfen, Aufgaben sperren, Konten sperren |

## 4. Bewusste Grenzen

- **Kein Echtgeld, keine Krypto, keine Umrechnung in irgendetwas mit Geldwert.**
- **Kein Ranking-Wettbewerb:** Es gibt keine öffentliche „Besthelfer:innen"-Tabelle —
  Hilfe ist keine Sportart.
- **Keine algorithmische Zuteilung:** Helfer:innen wählen selbst; die App ordnet niemandem
  Aufgaben zu.

## 5. Offene Punkte für Phase 1.1

- Sterne-Bewertung nach Abschluss
- Benachrichtigungen (Firebase Cloud Messaging, dann erstmals INTERNET-Berechtigung)
- Umkreis-Filter statt nur Kategorie-Filter
- Firebase-Anbindung (Auth + Firestore), Ersatz für das Demo-Repository — der Code ist
  so gebaut, dass `DemoRepository` durch eine `RemoteRepository` mit gleicher Oberfläche
  ersetzt werden kann
