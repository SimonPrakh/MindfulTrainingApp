# Backend & API Architecture Specification

**Проект:** Приложение для осознанных тренировок (Android Native)  
**Технологии:** Firebase (Firestore, Cloud Functions, Auth, Cloud Storage)

## 1. Cloud Firestore Database Schema (NoSQL)

База данных спроектирована по принципу **Local-First / Offline-First**. Локальное кэширование Firebase (через Jetpack Сompose ViewModel/StateFlow) гарантирует мгновенную реакцию приложения даже без интернета.

### 1.1 Коллекция: `users`
Хранит профили и глобальные настройки.
* `uid` (String): ID Firebase Auth
* `email` (String)
* `displayName` (String)
* `streaks` (Int): Актуальный стрик тренировок
* `settings` (Map):
  * `hapticsEnabled` (Boolean)
  * `wearOsLinked` (Boolean)
  * `theme` (String): "light" / "dark" / "auto"

### 1.2 Коллекция: `presets` (Таймеры и Звуки)
Хранит конфигурации для экрана «Главная (Быстрый старт)». Эта коллекция привязана к пользователю (Sub-collection или привязка по `userId`).
* `id` (String)
* `userId` (String)
* `type` (String): "static" | "pranayama" | "run"
* `baseTimeMs` (Long)
* `breathingPhases` (Map): `{ inhale: 4, hold_1: 7, exhale: 8, hold_2: 0 }`
* `psychologicalTimer` (Map): `{ duckingStartPct: 30, silenceStartPct: 70 }`
* `isAiGenerated` (Boolean): Сгенерировано ли AI

### 1.3 Коллекция: `complexes` (Тренировки и Схемы)
Цепочки тренировок, собранные через Drag-and-Drop (Разминка -> Планка -> Дыхание).
* `id` (String)
* `userId` (String)
* `title` (String)
* `sequenceIds` (Array of Strings): Ссылки на документы из `presets`

### 1.4 Коллекция: `sessions` (История и Аналитика)
Хранение логов от **Android Core Master** (GPS, Каденс, Пульс).
* `id` (String)
* `userId` (String)
* `timestamp` (Timestamp)
* `totalDurationMs` (Long)
* `complexId` (String): Опционально
* `metrics` (Map):
  * `avgHeartRate` (Int)
  * `avgCadence` (Int)
  * `gpsRoute` (Array of GeoPoints)

---

## 2. API: Firebase Cloud Functions (RPC / REST)

Для обеспечения безопасности API-ключей Google AI и сокрытия тяжелой логики, интеграция с LLM будет происходить через Cloud Functions (Серверные бессерверные функции).

### 2.1 Точка генерации тренировки (AI Тренер)
* **Endpoint:** `POST https://{region}-{project}.cloudfunctions.net/generateAiRoutine`
* **Request Body (JSON):**
  ```json
  {
    "userId": "usr_123",
    "goal": "Развитие контроля дыхания при стрессе",
    "timeLimitMins": 15,
    "injuries": ["Поясница"]
  }
  ```
* **Response Body (JSON - Text-to-JSON Parser):**
  ```json
  {
    "complexName": "Релаксация с защизой спины",
    "presets": [
       {"type": "pranayama", "phases": [4,7,8,0]},
       {"type": "static", "durationMins": 5, "notes": "Скручивания заменены на валики из-за спины"}
    ]
  }
  ```
* **Flow:** Android Native клиент шлет запрос -> Cloud Function вызывает Gemini LLM -> парсит JSON -> возвращает клиенту готовый объект для UI.

### 2.2 Точка Text-to-Audio (Синтез аудио-паттернов)
* **Endpoint:** `POST https://{region}-{project}.cloudfunctions.net/generateAudioSample`
* **Request Body:** `{ "prompt": "Глубокий гудящий звук тибетской чаши", "durationSec": 60 }`
* **Response:** URL сгенерированного файла в Firebase Storage (`gs://...`).
* **Логика работы:** Cloud Engine обращается к Audio API (напр. ElevenLabs / Vertex AI), сохраняет файл в Cloud Storage бакет и возвращает ссылку Android клиенту. Аудио-сервис начинает кэшировать и стримить (Gapless Looping).

---

## 3. Взаимодействие с Wear OS и Health Services

Синхронизация между Wear OS умными часами и смартфоном осуществляется на уровне **Data Layer API (Bluetooth)** для офлайн тренировок, а результаты выгружаются в глобальный Firestore `sessions` как только смартфон получает интернет.
