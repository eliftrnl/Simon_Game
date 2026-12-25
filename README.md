# Simon Game

[![Android CI](https://github.com/eliftrnl/Simon_Game/actions/workflows/android.yml/badge.svg)](https://github.com/eliftrnl/Simon_Game/actions/workflows/android.yml)

[Türkçe](README.tr.md)

An Android version of the classic Simon memory game. Each round adds a new color, and the player repeats the sequence in the same order.

![Simon Game screens](docs/images/screens.png)

## Features

- A color sequence that gets longer and faster every round
- Animated feedback on the color buttons
- Scores saved by player name
- Top 10 leaderboard stored on the device

## How to play

1. Enter your name and start the game.
2. Watch the colors.
3. When you see "Your turn!", tap the colors in the same order.
4. Each correct round gives 10 points. A wrong color ends the game.

## Built with

- Java 11, Android SDK (min API 24 / Android 7.0, target API 36)
- Material Design, ConstraintLayout, RecyclerView
- SharedPreferences and JSON for scores
- Gradle (Kotlin DSL), GitHub Actions

## Getting started

```bash
git clone https://github.com/eliftrnl/Simon_Game.git
cd Simon_Game
./gradlew installDebug
```

You can also open it in Android Studio and press **Run**.

## Code structure

| Class | Role |
|---|---|
| `UsernameActivity` | Player name and leaderboard |
| `GameActivity` | Sequence, animations and game rules |
| `ScoreboardActivity` | Result screen and saving scores |
| `LeaderboardAdapter` | Score list |

## License

[MIT](LICENSE)
