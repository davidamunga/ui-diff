# Tidepool for Android: ui-diff snapshot-mode demo

A small Jetpack Compose app used to show what ui-diff posts on a pull request for a native
mobile app. It is the Android twin of the web demo in `examples/demo-app` (same name, palette
and copy). Like that one, it is **not part of the skill**, and `.gitattributes` keeps it out of
release tarballs.

Screens: Home, Pricing, Stations and Settings. Each one has a [Paparazzi](https://github.com/cashapp/paparazzi)
test that records it on a Pixel 5 in light and dark (`app/src/test/java/…/snapshots/`), so the
suite writes 8 images. No emulator is needed: Paparazzi renders on the JVM.

```bash
cd examples/demo-android
./gradlew recordPaparazziDebug   # writes app/src/test/snapshots/images/*.png (needs JDK 21 and the Android SDK)
```

## How ui-diff runs on it

`.ui-diff.json` in this folder turns on snapshot mode:

```json
{ "snapshots": { "tool": "paparazzi", "dir": "examples/demo-android", "viewport": "Pixel 5" } }
```

ui-diff checks out base and head in their own worktrees, runs `./gradlew recordPaparazziDebug`
in each, and diffs the images the run wrote. The committed snapshots are never used as the
baseline and are never touched.

Locally, from the repo root:

```bash
bash skills/ui-diff/scripts/run.sh --base origin/main --config examples/demo-android/.ui-diff.json
```

In CI, any PR that touches `examples/demo-android/**` runs `.github/workflows/demo-android.yml`,
which sets up JDK 21 and Gradle and then uses this checkout's action with this config.

## Ideas for example PRs

| Change | What the comment shows |
|---|---|
| `Tide.radius` 20.dp → 8.dp in `Theme.kt` | an app-wide change on every screen |
| New Pricing headline or badge text | a copy change on one screen |
| Light `onSurfaceVariant` → a paler gray | muted text that is harder to read, in light only |
| Swap the two Home buttons | a layout move with no style change |
| Add a test for a new screen | an added snapshot (head only) |
