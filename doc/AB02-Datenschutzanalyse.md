# AB 02 — Datenschutz und NHPlus

> **Thema:** DSGVO im Kontext einer Pflegeheim-Anwendung
>
> **Zeitrahmen:** ~3-4 Unterrichtsstunden (inkl. ~1 UStd für die DSGVO-Webapp)

**Nach Bearbeitung dieses Arbeitsblatts könnt ihr:**
- konkrete Datenschutzverstöße in einer bestehenden Anwendung identifizieren
- Verstöße den relevanten DSGVO-Artikeln zuordnen
- technische Anforderungen für eine datenschutzkonforme Software ableiten

## Vorbereitung: DSGVO-Grundlagen erarbeiten

Bearbeitet **zuerst** die interaktive DSGVO-Webapp, um die notwendigen Grundlagen zu erarbeiten:

> **https://berndheidemann.github.io/DSGVO-LF5/**

Die dort vermittelten Inhalte bilden die Basis für die folgenden Aufgaben.

## Kontext: Besondere Kategorien personenbezogener Daten

NHPlus verwaltet Daten eines Pflegeheims. Pflegeheime verarbeiten **Gesundheitsdaten**, die laut Art. 9 DSGVO als *besondere Kategorien personenbezogener Daten* gelten. Das ist die **höchste Sensibilitätsstufe** — für die Verarbeitung gelten verschärfte Anforderungen.

Behaltet bei der folgenden Analyse im Hinterkopf: Es geht nicht nur um Namen und Adressen, sondern um psychische Zustandsbeschreibungen, Pflegestufen und medizinische Behandlungsprotokolle.

## Aufgabe 1: Verstöße in NHPlus identifizieren

Identifiziert, belegt und erklärt 10 Verstöße der Anwendung gegen die DSGVO. Erkennt ihr mehr als 10, nehmt die für euch 10 wichtigsten Verstöße. Gebt in der Spalte „DSGVO-Artikel“ nicht einfach den Artikel an — das ist für euch ja schon geschehen —, sondern den konkreten Absatz an. Erklärt in der 3. Spalte genau! Da, wo sinnvoll, auch unter Bezugnahme auf den Quellcode. Die Anzahl der Tabellenzeilen unten ist kein Limit — fügt so viele Zeilen hinzu, wie ihr braucht, und löscht ungenutzte.

### a) Sicherheitsmaßnahmen (Art. 32 DSGVO)

Untersucht, welche technischen Schutzmaßnahmen vorhanden oder **nicht** vorhanden sind. Tragt eure Analyse hier ein.

### b) Grundprinzipien der Datenverarbeitung (Art. 5 DSGVO)

Untersucht, ob die Anwendung die Grundprinzipien einhält. Tragt eure Analyse hier ein.

### c) Betroffenenrechte (Art. 15–22 DSGVO)

Untersucht, ob Patienten ihre Rechte ausüben können. Tragt eure Analyse hier ein.


## Aufgabe 2: Technische Anforderungen ableiten

Leitet aus euren Erkenntnissen aus der DSGVO-Webapp und Aufgabe 1 **für jeden gefundenen Verstoß eine konkrete technische Anforderung** ab, die NHPlus erfüllen muss, um datenschutzkonform zu sein.

Formuliert die Anforderungen so, dass sie als Grundlage für User Stories in [AB 03](AB03-User-Stories-Akzeptanzkriterien-Tasks-Testfaelle.md) dienen können.

---

## Relevante Ressourcen

- [Interaktive DSGVO-Webapp](https://berndheidemann.github.io/DSGVO-LF5/) (Grundlagen für die Analyse)
- [AB 01 — Analyse der Architektur](AB01-Analyse-der-Architektur.md) (technischer Kontext)
- [AB 03 — User Stories & Planung](AB03-User-Stories-Akzeptanzkriterien-Tasks-Testfaelle.md) (eure Anforderungen fließen hier ein)

---

*Weiter mit [AB 03 — User Stories & Planung](AB03-User-Stories-Akzeptanzkriterien-Tasks-Testfaelle.md)*
