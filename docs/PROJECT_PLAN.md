# NEXUS Project Plan

## Vision

NEXUS is a standalone Fabric client-side mod for Minecraft Java Edition, with a polished dark interface and practical, transparent utilities.

## Interface

- Right Shift opens and closes the Click GUI.
- Dark surfaces with purple accents and subtle blue gradients.
- Searchable module list with scrolling.
- Left-click toggles a module; right-click opens its settings.
- Smooth, restrained animations and rounded module cards.

## Initial feature targets

1. Coordinates HUD and configurable display.
2. Waypoints with names, dimensions, and distance display.
3. Client performance and visual quality-of-life options.
4. Inventory convenience tools that do not automate prohibited gameplay.
5. Visible-terrain notes and map annotations based only on information available to the client.

## Security and fair-play commitments

- No credential, session-token, or personal-data collection.
- No hidden telemetry, miners, obfuscated payloads, or unexplained network connections.
- No anti-cheat bypasses, stealth, or detection-evasion features.
- No claims to locate bases in hidden, unloaded, or otherwise unavailable terrain.
- Keep dependencies minimal and document any network behavior.

## Engineering milestones

- [ ] Pin and verify the Minecraft, Java, Fabric Loader, and mappings versions.
- [x] Establish the Gradle/Fabric project and package structure.
- [x] Implement the client entrypoint and Right Shift keybind.
- [ ] Build the Click GUI and module/settings framework (first visual prototype committed; module behavior/settings still pending).
- [ ] Add the first utility modules.
- [ ] Add automated build checks and verify a clean JAR build.
- [ ] Test in-game before publishing a release.

## Licensing

The project is intended to use GPL-3.0-or-later. Preserve all third-party copyright notices and comply with the licenses of any code or assets incorporated into the project.

## Status

Early source scaffold with a first Click GUI prototype. It has not yet been compiled or tested in-game; no release JAR is available.
