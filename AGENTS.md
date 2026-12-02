# THM agent notes

- Purpose (from `README.md`): validate HashMap operation complexity by collision-chain length `k`: `k <= 1` → O(1), `1 < k <= 7` → O(n), `k > 7` → O(log n).
- Repo state: `.gitignore`, `README.md`, `AGENTS.md`, `pom.xml` tracked. Java sources under `src/main/java/com/maxt/`: `HashMapBench.java`, `HashMapState.java`, `Keys.java`, `Benches.java`. `target/` is gitignored.
- Local toolchain: Java 25 (Temurin) and Maven 3.10.2 are installed.
- Build: `mvn clean compile` compiles all main sources and runs JMH annotation processor to generate `jmh_generated` classes in `target/classes/com/maxt/jmh_generated/`.
- **IMPORTANT: never compile outside Maven.** Do not run `javac` directly or rely on IDE auto-compile outside `mvn compile`. JMH annotation processor must generate `jmh_generated` bytecode during Maven compile; bypassing it produces `VerifyError`/`Unresolved compilation problems` at runtime because generated `*_jmhType` classes won't match benchmark method signatures.
- Benchmark run (JDK 25): `java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;..." com.maxt.HashMapBench` — requires `--add-opens` for JDK 25 + JMH 1.37 compatibility.
- Single benchmark class: `Benches` contains all three benchmark methods: `benchGetFromMapO1`, `benchGetFromMapOn`, `benchGetFromMapOlogn`. Run with `-j "Benches"` if filtering.
- Benchmark methods map keys: `KEY_O_1` → `mapO1`, `KEY_O_N` → `mapOn`, `KEY_O_LOGN` → `mapOlogn`, each initialized with its own size in `HashMapState.setUp()` (`initMap(O_1_SIZE)`, `initMap(O_N_SIZE)`, `initMap(O_LOGN_SIZE)` where `O_1_SIZE=1`, `O_N_SIZE=8`, `O_LOGN_SIZE=KEYS.length`).
- Code conventions: follow existing package structure, DTO patterns, and constructor injection; avoid raw types, `@SuppressWarnings`, and empty catch blocks.
- Before multi-file changes, output a brief plan and wait for confirmation.
