fun main() {
    for(i in 1..20) {
        val input =  WasiStdio.readAvailableText()
        input.lines()
            .filter { it.isNotEmpty() }
            .forEach { line ->
                println("Wasm received: $line")
            }
    }
}