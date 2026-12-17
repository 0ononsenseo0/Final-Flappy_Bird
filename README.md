# Final-Flappy_Bird

A Flappy Bird clone built in Java with [libGDX](https://libgdx.com/) as a Java course final project, supporting desktop (LWJGL3), web (GWT/HTML), and Android.

## Game Modes

From the main menu, you can choose between two modes:

- **Normal Mod**: Classic Flappy Bird gameplay—tap to jump, dodge pipes, score points as you pass through them, and game over on collision with a pipe or the ground.
- **Fat Bird Mod**: Heavy-gravity mode where colliding with pipes smashes them apart with sound effects instead of ending the run; the game only ends when the bird hits the ground.

## Controls

- **Main Menu**: Click `Normal Mod` or `Fat Bird Mod` to start.
- **In-Game**: Left-click (or tap) to make the bird flap upward.
- **Game Over Screen**: Displays your final score; click/tap anywhere to return to the main menu.

## Tech Stack

- **Language**: Java (source compatibility 8)
- **Framework**: [libGDX](https://libgdx.com/) `1.12.1`
- **Build Tool**: Gradle `8.10.2` (with Gradle Wrapper)

### Project Structure

```text
.
├── core/       # Shared game logic (Main, GameStateManager, States, Sprites)
├── lwjgl3/     # Desktop launcher (LWJGL3 for macOS / Windows / Linux)
├── html/       # Web target (GWT / WebGL)
├── android/    # Android launcher (automatically included when an Android SDK is detected)
└── assets/     # Sprites, background music, sound effects, and Scene2D UI skins
```

## Requirements & Running Locally

Running the desktop version only requires a **JDK (JDK 17 recommended; compiles targeting Java 8)**—Android Studio is not required:

```bash
# Run the desktop version
./gradlew lwjgl3:run

# Build a runnable desktop JAR (output in lwjgl3/build/libs/)
./gradlew lwjgl3:jar
```

> If `ANDROID_HOME` / `ANDROID_SDK_ROOT` is not set (or `sdk.dir` in `local.properties` does not exist), `settings.gradle` automatically skips the `android` module so the desktop and web modules build cleanly out of the box.

## Acknowledgements

- Core Flappy Bird architecture and gameplay mechanics followed the [libGDX Flappy Bird Tutorial Series (YouTube Playlist)](https://youtube.com/playlist?list=PLZm85UZQLd2TPXpUJfDEdWTSgszionbJy).
- Extended with a Scene2D main menu and game-over screen (`MenuState`, `DeadState`), scoring sound effects, and the custom **Fat Bird Mod** (`PlayModState` with breakable pipes and extra sound effects).
