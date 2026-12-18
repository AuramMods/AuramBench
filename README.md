# AuramBench

Bench it or it didn't happen.

AuramBench runs scripted measurements in disposable Auram clients and dedicated servers. The launcher owns provisioning, the CLI, the Benchmark button and reports. This repository owns the Forge mod, fixtures, route recorder, telemetry and tests. Auram owns the versioned scenarios and suites under `performance/aurambench`.

**Do not install this in a normal mods folder.** The launcher supplies the run directory and plan only to the benchmark processes. Without that assignment the mod registers no listeners or mixins.

## Build

Use JDK 17 and a clean matching [Auram checkout](https://github.com/AuramMods/Auram) with the pack jars present. Gradle looks in `../Auram` by default. Set `AURAM_PACK_DIR` or use `-PauramPack` for a different checkout. The build reads compile-only dependencies from `minecraft/mods` and shares the hidden-window sources under `tools/aurambliss-qa`. It never installs into the checkout.

```sh
./gradlew clean build -PauramPack="$PACK"
```

On Windows use `gradlew.bat`. `build/libs` contains the reobfuscated Forge jar and `hidden.jar`. On Apple Silicon, the Command Line Tools also build `background.dylib`. Only hidden tests need the agents. The supported pack uses Minecraft 1.20.1, Forge 47.4.10 and Java 17.

## Test and deliver

1. Stage `build/libs` as `tools/aurambench/runtime` in a disposable copy of the matching pack with Forge server libraries. Use the [agent runbook](https://github.com/AuramMods/auram_launcher/blob/main/docs/BENCHMARK.md) with `--pack` pointing at that copy. Run the headless factory, hidden client and dual Spark captures before changing the measurement contract.
2. Publish the reobfuscated jar and the two hidden helpers from the same build. Install the downloaded, verified assets under **`tools/aurambench/runtime`** in Auram, not `minecraft/mods`. When using `deploy-to-modpack`, pass that benchmark-only directory to the installer with `--mods-dir`.
3. Rebuild the launcher's embedded asset with `python3 scripts/package-benchmark.py "$PACK"` in the launcher checkout. The launcher carries these assets separately from game updates. Test the new bundle against the selected release.

See the [scenario and measurement guide](https://github.com/AuramMods/Auram/blob/main/tools/aurambench/README.md) for event codes, sampling boundaries, screenshots, workload assertions and custom tours.
