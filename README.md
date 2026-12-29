# FocusMode — Fabric 26.2

This is a starter source project for a client-side Minecraft Fabric mod.

## Current implementation
- Registers `/focusmode`.
- Toggles a client-side `ENABLED` flag and displays ON/OFF feedback.
- Includes a GitHub Actions workflow that builds the project and uploads the JAR.

## Important status
The requested visual features (rendering other players as Steve, replacing nametags with
`peej45`, and masking names in the player list and scoreboard) are **not implemented yet**.
Those require version-specific client rendering mixins and need to be tested against the
exact 26.2 client. This project does not pretend those features already work.

## Build on GitHub
1. Create a new GitHub repository named `FocusMode`.
2. Upload the contents of this folder to the repository root.
3. Open the **Actions** tab and enable workflows if GitHub asks.
4. Run **Build FocusMode** with **Run workflow**, or push a commit.
5. Download the `FocusMode-build` artifact from the completed workflow run.

The output JAR will be in `build/libs/` inside the build job artifact.

## Requirements
- Minecraft Java Edition 26.2
- Fabric Loader 0.19.5 or newer compatible with 26.2
- Java 25
- Gradle 9.7.1 or newer compatible with the configured Loom version

This is a client-side visual mod scaffold, not a server plugin.
