# CCA — Chess Coach Assistant
Android ARM64 prototype for offline bot practice and post-game review. User-started floating icon, expandable movable mini-board, manual legal moves, FEN/PGN import, undo, orientation, persisted position, approximate strength, UCI Stockfish analysis. No screen recording or accessibility access. Do not use external assistance in live human matches.

## Build
GitHub Actions builds the debug APK on push. The workflow bundles chess.js 1.4.0 and official Stockfish 17.1 for Android ARM64. Download artifact CCA-debug after a successful run. Open app, grant display-over-other-apps permission, then tap Start again. Drag the knight button to reposition, tap to expand, ± changes width, × stops. Android may restrict overlays on some screens. 

ELO 1000–1300 uses Skill Level 0 (not calibrated); 1320–3190 uses UCI_Elo; 3200 uses unrestricted strength (not guaranteed 3200). Engine lines show up to three candidates, scores from side to move. Strategy explanations are basic move facts, not full natural language coaching. Threat arrows and a graphical position editor are not implemented in 0.1.0. FEN/PGN imports are supported. 

## Third-party code
Chess.js BSD-2-Clause: https://github.com/jhlywa/chess.js/tree/v1.4.0
Stockfish GPLv3 source (unmodified official release): https://github.com/official-stockfish/Stockfish/tree/sf_17.1 ; binaries: https://github.com/official-stockfish/Stockfish/releases/tag/sf_17.1 . Redistribute with applicable license and corresponding source; CI copies license notices into APK. Source code here provided for user project; no affiliation with Chess.com.

Prototype, not built or tested on device in authoring environment.
