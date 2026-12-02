# Maintenance validation — 2026-12-02

## Scope and baseline

- Baseline: `b3d74b7` on upstream `master`.
- Working branch: `codex/maintenance-1.21.11`.
- Modrinth project `j7fKs8cB`: published version `1.0.15` (`tr47oDrQ`), Fabric, Minecraft 1.21.11. No open GitHub issues returned during inspection.
- Fix: the baseline registered only `/blaster`, despite documenting `/bb` and `/beanblaster`. Both documented commands now share the same command tree, and bare commands show help.
- No changes to the launcher formulas or saved setup format. GitHub branch/PR upload authorized; Modrinth publication is not included.

## Exact target

| Component | Version |
|---|---|
| Minecraft | 1.21.11 only |
| Java compile/runtime baseline | 21 |
| Build JDK | Temurin 21.0.13.1+2 |
| Fabric Loader | 0.18.4 (manifest minimum) |
| Fabric API | 0.141.4+1.21.11 (required) |
| Yarn mappings | 1.21.11+build.4 |
| Loom | 1.14.10 |
| Gradle | 9.2.1 |

Minecraft's downloaded official version metadata confirms release 1.21.11 and Java major version 21. No compatibility below 1.21.11 or with later Minecraft versions is claimed.

## Manual acceptance procedure

Use a separate Fabric 1.21.11 client with Fabric API and the final JAR:

1. Join a disposable world. Run `/bb` and `/beanblaster`; both should show help. This mod must not register `/blaster`.
2. Before setup, run `/bb 1250 -840`; confirm a setup warning and working `/bb setup`/`/bb help` chat links.
3. Run setup looking at air and then a non-magma block; both must reject the selection.
4. Look at a magma block and run `/beanblaster setup`. Run `/bb 1250 -840` and `/beanblaster 1250 -840`; results should match.
5. Reject noninteger and out-of-range coordinates. Open chat and cancel with Escape without executing; the saved position must remain unchanged.
6. Rejoin the world and confirm the saved setup persists. Switch dimension/world and confirm setup separation.

Automated command parsing does not verify in-game feedback, clickable links, persistence, or physical pearl landing accuracy.

## Automated result

- Gradle test build: successful; 1 JUnit test, 0 failures/errors, covering both aliases, help roots, setup/help/coordinate parsing, invalid inputs and absence of the old command.
- Final JAR: build/libs/bean-blaster-calculator-1.0.16.jar; manifest version 1.0.16, client entrypoint and icon present, Minecraft =1.21.11, Java >=21, Fabric Loader >=0.18.4, required Fabric API.
- Class major version: 65 (Java 21). No mixins declared; no JUnit/test classes bundled.
- SHA-512: 787ab576b16d06ce292cc904a50064a3358673eb7bd7603ccb097276dbba5f51fcee591f3c69abf7ac1cfffc34832bdc87dd02c42c5f0d5aa4edc383ba78d0d8
- Nonfatal Loom remapping and Gradle deprecation warnings occurred; build completed using the pinned Gradle 9.2.1.

## Runtime result

- Observed: isolated development client loaded Bean Blaster Calculator 1.0.16 on Minecraft 1.21.11 with Fabric Loader 0.18.4 and Fabric API 0.141.4; title menu and world creation screen opened.
- In-world commands and persistence remain unverified. Computer Use was stopped by the user before world creation completed.
- The user requests that future in-game tests be performed by them with explicit instructions. Do not treat upload approval as a report that these tests passed.
