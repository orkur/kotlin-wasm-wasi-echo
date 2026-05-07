fun main() {
    while (true) {
        val input = WasiStdio.readAvailableText()

        if (input == "") break

        input.lines()
            .filter { it.isNotEmpty() }
            .forEach { line ->
                WasiStdio.writeText("Wasm received: $line\n")
            }
    }
}