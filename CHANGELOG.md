# Changelog

## 1.0.16 — maintenance

- Register the documented `/bb` and `/beanblaster` commands instead of `/blaster`, avoiding ownership of another mod's command.
- Show help when either command is entered without arguments; correct clickable command suggestions.
- Align the build version, Minecraft/Fabric badges, configuration example and Modrinth links with the implementation.
- Add command parsing regression coverage for both aliases and invalid coordinates.
- Keep the exact Minecraft 1.21.11 target, Fabric Loader 0.18.4+, Fabric API and Java 21. No backports or unverified later-version compatibility.
