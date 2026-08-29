# Detective Cat

<img src="assets/icon.png" width="96" alt="Detective Cat icon" />

A daily trivia notification app for Android. Every day (or on demand), Detective Cat sends a non-dismissible notification with a random fact from one of 11 categories — Math, Random, Language, Geography, History, Nature, Art, Biology, Movies, Games, and Sports.

## Features

- Non-dismissible daily notification with a random fact, expandable to show the full text
- 440 curated facts across 11 categories, served from a GitHub Pages-hosted JSON file
- Works offline after the first successful fetch (cached locally)
- "He aprendido" button on the notification to confirm you read the fact and earn random Neuronas (5-12)
- "Regenerar" button to pull a new fact on demand
- Home screen with a live progress bar image that fills up as facts are shown, capped off with a confetti + sound celebration at 100%
- Settings: dark/light theme, preferred category weighting, and an option to loop back through all facts once they run out

## Data source

Facts are served from [`datos.json`](https://DetectiveCat777.github.io/datos.json), hosted via GitHub Pages on a separate repository. Editing that file adds or removes facts without needing to rebuild the APK.

## Installation

Download the latest APK from the [Releases](../../releases) page and install it manually (enable "install from unknown sources" if needed).

## Building from source

Built entirely from Termux using `aapt2` → `javac` → `d8` → `uber-apk-signer`, no Android Studio required.

**Author:** Juha (CraftPlay777)
**License:** MIT
