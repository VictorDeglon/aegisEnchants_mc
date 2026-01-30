# AegisEnchants

Paper plugin for Minecraft 1.21 implementing extended enchant progression and an endgame Aegis forge.

Features implemented in this initial release:
- Config-driven max levels for enchants (defaults included in `config.yml`).
- Diminishing returns for levels above vanilla caps (LOG/EXP/CUSTOM stubs).
- Aegis forge interaction (right-click enchanting table with beacon nearby) that consumes a nether star and tags the worn armor with Aegis tier 1.
- Commands: `/ascench reload`, `/ascench givebook <player> <enchant> <level>`, `/ascench forge`, `/ascench debug <player>`, `/ascench setAegis <player> <tier>`.
- Anti-exploit validation on join and inventory click (basic placeholder logic).

Notes & next steps:
- This is a conservative first implementation focusing on structure: balancing curves, GUI, detailed recipe consumption, points-based XP cost, book-combining GUI, and more protective checks should be implemented and tuned.
- To build: run `mvn package` in the project root. The resulting jar will be in `target/`.

Balance philosophy (defaults): VI–X are prestige levels with diminishing returns; Aegis is intentionally expensive and slow to obtain.
# aegisEnchants_mc