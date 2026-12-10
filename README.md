# NEXUS

A standalone, client-side Fabric utility mod for Minecraft Java Edition.

## Current target

- Minecraft: 26.3
- Java: 25
- Fabric Loader: 0.20.1
- Fabric Loom: 1.19-SNAPSHOT
- Fabric API: 0.166.0+26.3

These version pins are based on Fabric's developer version selector. Re-check the official [Fabric Develop page](https://fabricmc.net/develop/) before building if newer compatible releases are published.

## Current status

Early source scaffold — **not yet a finished client or tested release JAR**.

The current source registers a Right Shift keybinding. The Click GUI and modules are not implemented yet.

## Build

A Gradle wrapper has not been added yet. With a compatible Gradle installation and Java 25:

```powershell
gradle build
```

The remapped mod JAR will be produced under `build/libs/`.

## Project principles

- Client-side utilities using information available to the client.
- No anti-cheat bypass, stealth, detection evasion, or hidden-terrain scanning.
- No credential collection, token access, hidden telemetry, miners, or unexplained network traffic.
- Keep dependencies minimal and disclose behavior.

## License

Intended to be distributed under GPL-3.0-or-later. Third-party components retain their own notices and licenses.
