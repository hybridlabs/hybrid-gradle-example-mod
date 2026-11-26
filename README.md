# Example Mod

A minimal Minecraft mod for Fabric and NeoForge, built with
[hybrid-gradle](https://github.com/hybridlabs/hybrid-gradle). Copy it to start a new mod.

The branch name is the Minecraft version it targets: `1.21.1`, `1.21.11`, `26.1.2`, `26.2` and
`26.3`. `main` tracks 1.21.1.

## Layout

| Path | Contents |
| --- | --- |
| `common` | Code shared by both loaders, compiled into each loader's jar |
| `fabric` | The Fabric entrypoint and platform implementation |
| `neoforge` | The NeoForge entrypoint and platform implementation |

The build scripts only list what is specific to the mod. Everything else — Minecraft, mappings,
loaders, Kotlin runtimes, runs, repositories and publishing — comes from hybrid-gradle.

- `ExampleMod.init()` in common is called by each loader's entrypoint.
- `PlatformHelper` is how common code asks the loader for something. Each loader implements it
  and names the implementation in `META-INF/services`.
- Mixins live in `common/src/main/java` and are listed in `example_mod.mixins.json`, which
  `fabric.mod.json` and `neoforge.mods.toml` both load.

## Starting a new mod

1. Set `mod_id`, `mod_name`, `group`, `description` and `license` in `gradle.properties`.
2. Set `rootProject.name` in `settings.gradle`.
3. Rename the `dev.hybridlabs.example` package, `ExampleMod.MOD_ID`, the mixin config and the
   `id` in `fabric.mod.json` (the one field that cannot use a placeholder).
4. Update the links in `fabric.mod.json`, `neoforge.mods.toml` and `CHANGELOG.md`.

## Running

    ./gradlew build
    ./gradlew :fabric:runClient
    ./gradlew :neoforge:runClient

In IntelliJ, set "Build and run using" to Gradle, otherwise the metadata placeholders are not
expanded.

## Publishing

1. Set `modrinth_id` and `curseforge_id` in `gradle.properties`.
2. Bump `version`, and add a `## [<version>]` section to `CHANGELOG.md`.
3. `./gradlew publishMods -PdryRun` to check, then `./gradlew publishMods`.

Each loader lists its required mods in `publishMods.platforms.configureEach` in its build script.

## Data generation

Fabric data generation is configured in `fabric/build.gradle`, and its output is shared with
NeoForge automatically:

```groovy
fabricApi {
    configureDataGeneration {
        modId = mod_id
        outputDirectory = file('src/generated/resources')
    }
}
```

Add a `fabric-datagen` entrypoint to `fabric.mod.json` and run `./gradlew :fabric:runDatagen`.
