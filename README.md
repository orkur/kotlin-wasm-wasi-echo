
# Kotlin/Wasm WASI echo

###### Project based on template provided [here](https://github.com/Kotlin/kotlin-wasm-wasi-template)

A small Kotlin/Wasm project targeting the WASI environment.

The program reads text from standard input and prints every received line back to standard output with a prefix:
```
Wasm received: [input]
```

The project uses Kotlin Multiplatform with the `wasmWasi` target and runs the generated WebAssembly output in a non-browser runtime.

## Requirements
- JDK 21
- Node.js
- Gradle wrapper included in the project

## Project architecture
the source code is placed in `src/wasmWasiMain`


## Build
`./gradlew build`

To compile development executable directly:

`./gradlew compileDevelopmentExecutableKotlinWasmWasiOptimize`

The generated WebAssembly files are located in:
`build/compileSync/wasmWasi/main/developmentExecutable/kotlin/`

## Run
To run use custom Gradle task:
`./gradlew runWasm`

The task compiles the Kotlin/Wasm code and runs WASI executable using Node.js as a non-browser runtime

### Usage
To run project with piped input:

`"hello'nworld'n" | .\gradlew runWasm`

## License

Licensed under the Apache License 2.0.