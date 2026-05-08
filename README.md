# MiniMami

Eine Android-App für Eltern, die gebrauchte Kinderartikel in ihrer Region anbieten oder suchen möchten.

---

## Features

-  Angebotsliste mit Titel, Kategorie, Größe/Alter, Ort und Preis
-  Laden der Angebote über eine REST-API (Django Backend)
-  Unterstützung für feste Preise, Verhandlungsbasis und „Zu verschenken"
-  Bottom Navigation mit den Bereichen Angebote, Hilfe & Profil

---

## Techstack

### Android App
- **Kotlin** mit **Jetpack Compose**
- **Material3** für UI-Komponenten
- **Retrofit** + **OkHttp** für API-Kommunikation
- **ViewModel** + **Repository Pattern** für Architektur
- **Gson** für JSON-Parsing

### Backend
- **Django** (REST API)
- Endpunkt: `GET /api/items/`

---

## Projektstruktur

```
app/src/main/
├── MainActivity.kt               # Einstiegspunkt, Navigation
├── model/
│   └── Offer.kt                  # Datenmodell
├── data/
│   ├── OffersRepository.kt       # Interface
│   ├── NetworkOffersRepository.kt
│   └── FakeOffersRepository.kt   # Für lokales Testen
├── network/
│   ├── NetworkModule.kt          # Retrofit-Konfiguration
│   ├── OffersApiService.kt       # API-Endpunkte
│   └── dto/
│       └── OfferDto.kt           # API-Datenmodell + Mapping
└── ui/
    └── offers/
        ├── OffersScreen.kt       # UI
        └── OffersViewModel.kt    # State Management
```

---

## Lokale Entwicklung

### Voraussetzungen
- Android Studio
- Python 3.x + Django (für das Backend)

### Backend starten
```bash
cd backend
pip install -r requirements.txt
python manage.py runserver
```

### App konfigurieren
In `NetworkModule.kt` die `BASE_URL` anpassen:
- **Emulator:** `http://10.0.2.2:8000/`
- **Echtes Gerät:** `http://<DEINE-IP>:8000/`

### Offline testen
In `OffersViewModel.kt` das Repository wechseln:
```kotlin
private val repository: OffersRepository = FakeOffersRepository()
```

---

## Geplante Features

- [ ] Detailansicht für Angebote
- [ ] Benutzerprofile
- [ ] Angebote erstellen und verwalten
- [ ] Hilfe & Spendenbereich

---

## Lizenz

Privates Projekt – alle Rechte vorbehalten.
