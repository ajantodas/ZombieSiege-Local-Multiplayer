# Zombie Siege – Local 4 Player Co-op (Java Swing)

## Requirements
- JDK 11 or newer
- One Windows PC and one keyboard (no host, server, IP, Wi-Fi or Internet required)

## Run
Double-click `run.bat`, or run in PowerShell from this folder:
```powershell
.\run.bat
```
Or compile manually:
```powershell
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

## How to play
1. Start the game.
2. Press Enter or click to start.
3. Enter all four player names in the name setup dialog.
4. All four players enter the same game world immediately.

## Keyboard controls
- Player 1: WASD move, F shoot, Shift sprint, R reload, 1/2/3 weapons, V or Space melee, G grenade.
- Player 2: Arrow keys move, Right Ctrl shoot.
- Player 3: I/J/K/L move, U shoot.
- Player 4: Numpad 8/5/4/6 move, Numpad 0 shoot.
- P / Esc pause; M sound.

The original Zombie Siege map, zombies, waves, weapons, shop, pickups, boss waves, effects and single-player combat systems are retained. P2-P4 use independent movement, health and keyboard shooting; all players share the same world, zombie waves, kills and score.
