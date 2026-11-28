#!/usr/bin/env bash
set -euo pipefail
rev=92da3a134970547e9664326c7e21bc873e40f9d7
base="https://raw.githubusercontent.com/lichess-org/lila/$rev/public/piece"
target="app/src/main/assets/pieces"
licenses="app/src/main/assets/licenses"
mkdir -p "$target" "$licenses"
export base target
for set in cburnett merida chessnut fantasy spatial celtic rhosgfx; do
  mkdir -p "$target/$set"
  for c in w b; do
    for p in K Q R B N P; do printf '%s %s\n' "$set" "$c$p"; done
  done
done | xargs -P 8 -n 2 bash -c 'curl -fsSL --retry 3 "$base/$0/$1.svg" -o "$target/$0/$1.svg" && grep -q "<svg" "$target/$0/$1.svg"'
test "$(find "$target" -name '*.svg' | wc -l)" -eq 84
curl -fsSL --retry 3 "https://raw.githubusercontent.com/lichess-org/lila/$rev/COPYING.md" -o "$licenses/pieces-upstream-COPYING.md"
curl -fsSL --retry 3 https://raw.githubusercontent.com/maurimo/chess-art/main/LICENSE -o "$licenses/pieces-MIT.txt"
curl -fsSL --retry 3 https://raw.githubusercontent.com/LexLuengas/chessnut-pieces/master/LICENSE.txt -o "$licenses/pieces-Apache-2.0.txt"
curl -fsSL --retry 3 https://www.gnu.org/licenses/old-licenses/gpl-2.0.txt -o "$licenses/pieces-GPL-2.0.txt"
curl -fsSL --retry 3 https://creativecommons.org/publicdomain/zero/1.0/legalcode.txt -o "$licenses/pieces-CC0.txt"
cp PIECE-CREDITS.md "$licenses/PIECE-CREDITS.md"
