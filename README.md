# 🎯 Wishlist — Android Application (Kotlin | Jetpack Compose)

A **modern Android application** built using **Kotlin**, **Jetpack Compose**, and **Room Database** that allows users to create, edit, and manage a personal wishlist.  
This project is designed to demonstrate **core Android development fundamentals**, clean architecture, and production-ready coding practices suitable for **Android Internship and SDE roles**.

---

## 📌 Overview

The Wishlist app focuses on building a **well-architected Android application** rather than maximizing features.  
It showcases:

- Declarative UI using **Jetpack Compose**
- **MVVM architecture** with clear separation of concerns
- Local data persistence using **Room**
- Reactive UI updates using **Kotlin Flow**
- Material Design 3–compliant UI

The goal of this project is to reflect **how an Android engineer structures, reasons about, and maintains an application**.

---

## 🖥️ Demo

<p align="center">
  <img src="https://github.com/Sourasamanta/ScreenShots/blob/main/Wishlist/WishlistDemo.gif" width="240px" alt="Wishlist Demo"/>
</p>

---

## 📸 Screenshots

<p align="center">
  <img src="https://github.com/Sourasamanta/ScreenShots/blob/main/Wishlist/Wishlist1.jpeg" width="240px" alt="Wishlist Home"/>
  <img src="https://github.com/Sourasamanta/ScreenShots/blob/main/Wishlist/Wishlist2.jpeg" width="240px" alt="Add Wish"/>
  <img src="https://github.com/Sourasamanta/ScreenShots/blob/main/Wishlist/Wishlist3.jpeg" width="240px" alt="Empty State"/>
</p>

---

## ✨ Features

- **Create Wishlist Items** with title and description
- **Edit Existing Items** with immediate UI updates
- **Swipe to Delete** using Material Design gestures
- **Local Persistence** using Room (SQLite)
- **Reactive UI** powered by Kotlin Flow
- **Jetpack Compose UI** (fully declarative)
- **Compose Navigation** for multi-screen flow
- **Responsive Layouts** across device sizes

---

## 🏗️ Architecture

### Architectural Pattern
- **MVVM (Model–View–ViewModel)**
- **Repository Pattern** for data abstraction
- **Unidirectional Data Flow** for predictable state updates

### Design Principles Applied
- UI and business logic are **strictly separated**
- Database operations are executed using **coroutines**
- UI reacts automatically to data changes via **Flow**
- All state changes are explicit and observable

---

## 🧰 Tech Stack

| Layer | Technology |
|------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose |
| Design System | Material Design 3 |
| Database | Room |
| Async | Kotlin Coroutines |
| State Management | Flow / StateFlow |
| Architecture | MVVM + Repository |
| Navigation | Compose Navigation |

---

## 🚀 Getting Started

### Requirements
- Android Studio (Hedgehog / Iguana or newer)
- Minimum SDK: 24
- Target SDK: 34
- Kotlin 1.9+

### Setup & Run

```bash
git clone https://github.com/yourusername/wishlist-android.git
cd wishlist-android
./gradlew build
````

Run the app using an emulator or physical device from Android Studio.

---

## 🧪 Example Use Cases

### Add Wish

* User enters title and description
* Data is persisted via Room
* UI updates instantly using Flow

### Edit Wish

* Existing wish is modified
* Database updated through ViewModel
* UI recomposes without manual refresh

### Delete Wish

* Swipe gesture triggers deletion
* Item removed from database
* List updates reactively

---

## 🎓 Learning Outcomes

This project demonstrates skills expected from **Android Intern / SDE candidates**, including:

* Jetpack Compose fundamentals
* MVVM and Repository patterns
* Local persistence using Room
* Coroutine-based asynchronous operations
* Reactive UI using Flow
* Clean, maintainable Android code

---

## ⚠️ Limitations

* Offline-only (no cloud sync)
* No authentication or user profiles
* No automated unit or UI tests yet
* No search or filtering functionality
* Dark mode not implemented

---

## 🛣️ Roadmap

* Add search and filtering
* Introduce categories/tags
* Implement dark mode
* Add Firebase sync
* Add priority levels
* Write unit and UI tests

---

## 🤝 Contributing

Contributions are welcome.

1. Fork the repository
2. Create a feature branch
3. Commit changes with clear messages
4. Open a Pull Request

---

## 📝 License

Licensed under the **MIT License**.

---

<p align="center">
  Built with Kotlin & Jetpack Compose
</p>

<p align="center">
  ⭐ Star the repository if you find it useful
</p>
