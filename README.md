# 🎬 K-Drama Watchlist Tracker (Java CLI)

A persistent, menu-driven K-Drama watchlist application built in Java to organize dramas alphabetically with ratings and watch statuses.

## ✨ Features
- **Automatic A–Z Sorting:** Uses Java's `TreeMap` to keep all drama titles sorted alphabetically.
- **Object-Oriented Design:** Models each entry with a custom `Drama` class (`rating`, `status`, and overridden `toString()`).
- **Persistent Storage:** Automatically saves and loads watchlist data using `FileWriter`, `PrintWriter`, and `Scanner` (`dramas.txt`).
- **Full CRUD Menu:** View, add/update, and delete dramas interactively via console input.

## 🛠️ Tech Stack
- **Language:** Java (JDK)
- **Concepts Used:** OOPs, Collections (`TreeMap`), File I/O, Exception Handling
