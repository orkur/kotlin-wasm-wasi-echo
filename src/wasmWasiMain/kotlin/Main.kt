fun main() {
    for(i in 1..20) {
        val input =  WasiStdin.readAvailableText()
        println("Wasm received: $input")
    }
}