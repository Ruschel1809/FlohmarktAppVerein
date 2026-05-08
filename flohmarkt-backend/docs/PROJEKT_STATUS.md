# 📌 Projekt-Snapshot  
## MiniMami – Familienflohmarkt & Hilfeplattform  
**Stand: heute**

---

## 1️⃣ Projektidee & Ziel

**MiniMami** ist eine lokale Plattform für Familien (Baby → Teenager), mit zwei Hauptzielen:

### 1. Nachhaltiger Austausch von Dingen
- Gebrauchte Kleidung, Spielzeug, Ausstattung
- Besonders für Mütter, die keinen Flohmarkt-Stand betreuen können
- Lokaler Fokus: Abholung im Alltag, keine Versandlogik

### 2. Koordinierte Hilfe & Spenden
- Für geflüchtete Familien und Familien in Not
- Klare Bedarfe (z. B. „Kinderwagen gesucht“)
- Vermeidung chaotischer Chat-Ketten
- Transparenz: Was wird gebraucht, was ist bereits abgedeckt

Zusätzlich:
- Organisation realer Flohmärkte (Kuchen statt Standgebühr)
- Spendenüberschüsse fließen in Spielgeräte für Gemeinde, Schulen und Kindergärten

---

## 2️⃣ Technische Architektur

### 📱 Android-App
- **Sprache:** Kotlin  
- **UI:** Jetpack Compose  
- **Architektur:** saubere Trennung  
  - `ui/` – Screens & ViewModels  
  - `data/` – Repositories (Fake & Network)  
  - `model/` – Domänenmodelle (z. B. `Offer`)  
  - `network/` – Retrofit, DTOs, API-Service  
- **Ziel:** minimale Refactorings in späteren Phasen

### 🖥 Backend
- **Framework:** Django  
- **API:** Django REST Framework  
- **Datenbank:** Standard Django (lokal)  
- **Ziel:** sichere API, klare Permissions, später erweiterbar

---

## 3️⃣ Aktueller Stand – Android

### ✅ Fertig / vorhanden
- Projektstruktur sauber angelegt
- Version Catalog (`libs.versions.toml`) bereinigt & stabil
- Jetpack Compose lauffähig
- Navigation vorbereitet (Angebote / Hilfe / Profil)
- Angebotsliste mit Repository-Pattern
- ViewModel + UI-State vorhanden
- Retrofit + OkHttp Logging eingebunden
- `NetworkModule.kt` korrekt:
  ```kotlin
  BASE_URL = "http://10.0.2.2:8000/"
- Network-Security-Thema erkannt (Cleartext HTTP)

---

### ⚠️ Wichtig

AndroidManifest **muss enthalten**:

- `android.permission.INTERNET`
- `<application android:usesCleartextTraffic="true" ... />`

---

## 4️⃣ Aktueller Stand – Backend

### ✅ Klar
- Django-Projekt: `familienflohmarkt`
- App: `core`
- `models.py` war leer (bewusster Neustart)
- Serverstart (`runserver`) verstanden & funktioniert

### 🔨 In Arbeit
- Modell `Item` (Angebote) definiert
- Migrationen erklärt & Bedeutung verstanden

### ❗ Aktueller Blocker
- Entscheidung über **Admin / Superuser** bewusst vertagt
- Ziel: keine unsichere Zwischenlösung, kein späteres Aufräumen

---

## 5️⃣ Sicherheits-Grundsätze

- **Admin / Superuser**
  - Nur für Orga / Pflege von Daten
  - Nicht Teil der normalen App-Nutzung
- **API-Permissions**
  - Lesen: öffentlich (GET)
  - Schreiben: nur authentifiziert
- **Kein `AllowAny` in Produktion**
- Entwicklung ≠ Produktion (klar getrennt gedacht)

---

## 6️⃣ Bewusste offene Entscheidungen

Diese Punkte sind absichtlich noch offen:

1. **Superuser / Admin jetzt oder später**
2. **Auth-Strategie für App**
   - Token, E-Mail, ggf. eingeschränkter anonymer Zugriff
3. **Hilfe-Modul**
   - Modelle: `HelpCase`, `Need`, `Pledge`
   - API-Endpunkte noch nicht umgesetzt

---

## 7️⃣ Nächster sinnvoller Einstieg

Beim Wiedereinstieg:

1. Entscheidung: *Admin ja oder nein*
2. `/api/items/` stabil zum Laufen bringen
3. Erst danach:
   - Hilfe/Spenden-Modelle
   - Help-Screen in der App

---

## 8️⃣ Nutzung dieses Snapshots

Empfohlen:

- Als `PROJECT_STATUS.md` im Projekt ablegen
- Oder bei neuem Chat als Startkontext einfügen

---

## 🧭 Abschluss

Das Projekt ist:

- strukturell sauber
- sicherheitsbewusst
- bewusst nicht „schnell gehackt“