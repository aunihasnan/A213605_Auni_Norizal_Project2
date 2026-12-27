# FocusBloom – Project 2

**Student Name:** Auni Fatinah Binti Nor Hasnan  
**Matric Number:** A213605  
**Course:** TM2213 – Mobile Application Programming  
**Instructor:** Norizal  
**SDG Theme:** SDG 4 – Quality Education

---

## 1. Project Description

FocusBloom is an Android productivity and study management application developed to support students in building better study habits and improving their learning experience.

The application uses the Pomodoro technique to encourage focused study sessions, allowing students to manage their study time, organise tasks, monitor their progress and stay motivated throughout their learning journey.

This Project 2 version extends the original FocusBloom application developed in Project 1 by introducing local database persistence, cloud integration, public REST API integration and GPS functionality.

The application aims to support **Sustainable Development Goal 4 (SDG 4): Quality Education** by encouraging effective learning habits, self-discipline and better time management among students.

## 2. SDG Theme – SDG 4: Quality Education

FocusBloom supports SDG 4 by providing students with digital tools to improve their study routines and learning productivity.

The application encourages:
- Consistent and focused study habits through the Pomodoro technique.
- Better organisation of academic tasks and study schedules.
- Self-monitoring of completed study sessions.
- Motivation and positive learning experiences through daily motivational quotes.
- A collaborative learning environment through the Community Garden feature.

## 3. Main Features

### 3.1 Focus Timer
- Pomodoro-based study timer.
- Allows users to start and complete focused study sessions.
- Displays study session summaries.

### 3.2 Study Planner and Task Management
- Create and manage study tasks.
- Organise academic activities.
- Track study task progress.

### 3.3 Local Database – Room
- Stores study tasks and completed study sessions locally.
- Preserves records even after the application is closed.
- Stores completed session information, including study duration and location details.

### 3.4 Cloud Integration – Firebase Firestore
- Stores study achievements in Firebase Firestore.
- Displays shared study achievements through the Community Garden feature.
- Supports cloud-based data retrieval.

### 3.5 Public REST API – Retrofit
- Integrates the ZenQuotes public API.
- Retrieves random motivational quotes.
- Displays quotes and their authors in the Daily Motivation screen.

### 3.6 GPS and Location Services
- Uses the device's location service to retrieve the user's current location.
- Obtains location information when completing a study session.
- Saves available location details together with completed session records in the local database.

### 3.7 Additional Screens
The application includes the following screens:
1. Home
2. Session Summary
3. Study Planner
4. My Study Tasks
5. Collection
6. Community Garden
7. Daily Motivation
8. About

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| Android Studio | Development environment |
| Jetpack Compose | User interface development |
| Room Database | Local data persistence |
| Firebase Firestore | Cloud data storage |
| Retrofit | REST API integration |
| ZenQuotes API | Motivational quote retrieval |
| Fused Location Provider | GPS and location services |
| Android Emulator | Application testing |

## 5. Setup Instructions

### Prerequisites
- Android Studio
- Android SDK
- Kotlin support
- Internet connection
- Android Emulator or Android device

### Installation

1. Clone or download this repository.
2. Open Android Studio.
3. Select **Open** and choose the downloaded project folder.
4. Allow Gradle to sync and download the required dependencies.
5. Configure Firebase using your own Firebase project configuration.
6. Ensure that the required Firebase Firestore service is enabled.
7. Check the application's location permissions when running the application.
8. Select an Android Emulator or connected Android device.
9. Click **Run** to build and launch FocusBloom.

**Note:** Firebase configuration files and credentials must be configured separately where required. Do not upload private API keys or sensitive configuration files to a public repository.

## 6. Project Structure

The project is organised into different components to support application development and data management.

- `app/` – Main Android application module.
- `app/src/main/java/` – Kotlin source code.
- `app/src/main/res/` – Application resources.
- `app/src/main/AndroidManifest.xml` – Application configuration and permissions.
- `gradle/` – Gradle wrapper files and configuration.

---

**FocusBloom – Grow Your Focus, One Session at a Time.**
