# Current State — Letterbox

Session handoff. Read this first to resume.

## Where we are (2026-11-25)

**Live on the RuneLite Plugin Hub** (first release merged 2026-06-24, Hub PR #12642).

**New: position settings (issue #2), passed in-game 2026-11-25.** Two settings, Horizontal position
and Vertical position (0-100%, default 50% = centered), let the play area sit anywhere in the black
space, e.g. 100% horizontal = right next to the side panel. Randall tested on his MacBook Pro dev
client: sliders across the full range, side panel open/closed, window resize; clicks stayed aligned.
Merged to `master`; a Plugin Hub update PR bumps the pinned commit (see below).

Repo: **https://github.com/randall-hash/letterbox** (`master`). Local copies: `~/viewport-shrink` on
the Mac Mini and on the MacBook Pro (folder name predates the rename; harmless).

## Issue #2: overlays in the black space (decided: not now)

The requester also asked to drag infoboxes/overlays into the black area. Not built, by Randall's
call (2026-11-25). Why: RuneLite paints overlays inside the game frame and clamps placement and
dragging to the game area (`OverlayRenderer.clampOverlayLocation` uses `client.getRealDimensions()`;
drags outside `canvasRect` are ignored). Letterbox shrinks the engine component, so the black area
is outside the game and unreachable. The only route would be a redesign: keep the engine full size
and box the game's own interface inside it. That is unproven (the game re-lays out its interface)
and sits close to the Hub rule against moving inventory / 3D click zones. Reply posted on the issue
(left open as an idea). Revisit only if more people ask; start with a throwaway feasibility test.

## What's done

- Package `com.letterbox`, classes `LetterboxPlugin` / `LetterboxConfig` / `LetterboxPluginTest`,
  config group `letterbox`. Config keys: `targetWidth`, `targetHeight`, `horizontalPosition`,
  `verticalPosition`. Never rename them without a migration.
- Core mechanism: resize the **game engine component** (`canvas.getParent()`), not the canvas, so
  the game reflows and hit-detection follows. Resizing the canvas alone only crops.
- Click-alignment fixes: 1px forced-resize on a reposition (client only refreshes its mouse mapping
  on a real resize, not a move) + a 200ms debounce so a window resize settles before the final
  re-apply. Position changes are moves, so they reuse this.

## Key technical insight (don't relearn this)

`client.getCanvas().getParent()` is the obfuscated game engine (class `client`). The engine renders
at its own size; the canvas is its child. The injected client refreshes mouse→canvas mapping only
on resize, never on a pure move — that's the root of every click-desync we hit.

## Releasing an update to the Plugin Hub

1. Commit to the letterbox repo and `git push origin master`.
2. In the fork `randall-hash/plugin-hub`, sync with upstream, branch, set `commit=` in
   `plugins/letterbox` to the new letterbox HEAD, push, open a PR to `runelite/plugin-hub`.
3. CI builds it; a reviewer merges; users get it on their next client start.

## How to test

From the repo root: `./gradlew run --no-daemon` (log in with Jagex dev credentials, see README) →
Resizable – Classic, maximize → enable **Letterbox**. Verify: reflow looks right; clicks land
correctly with sidebar open AND closed; after resizing the outer window; at several position values.

Gotchas:
- Launch it from a Terminal on the machine itself. Started over SSH, Java runs headless (no window),
  and a Gradle daemon started over SSH makes every later run headless too: `./gradlew --stop` first.
- `~/.runelite/sideloaded-plugins/` must not hold an old `letterbox.jar`; dev clients load it
  alongside the build and the two fight over the position. The June jar was moved on the MacBook
  Pro to `~/.runelite/letterbox-backup-2026-11-25/` (2026-11-25).
- Errors from other installed Hub plugins (RuneProfile, Loadout Lab) at startup are not Letterbox's.
