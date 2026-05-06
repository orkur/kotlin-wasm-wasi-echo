import kotlin.wasm.unsafe.UnsafeWasmMemoryApi
import kotlin.wasm.unsafe.withScopedMemoryAllocator

// via https://github.com/WebAssembly/WASI/blob/wasi-0.1/preview1/docs.md#-fd_readfd-fd-iovs-iovec_array---resultsize-errno
// and https://linux.die.net/man/2/readv
@WasmImport("wasi_snapshot_preview1", "fd_read")
external fun fdRead(
    fd: Int,
    iovs: Int,
    iovsLen: Int,
    nread: Int
): Int
object WasiStdin {
    private const val STDIN = 0



    @OptIn(UnsafeWasmMemoryApi::class)
    fun readSign() : Char = withScopedMemoryAllocator { alloc ->
        val bufferSize = 1
        val bufferPtr = alloc.allocate(bufferSize)

        val nreadPtr = alloc.allocate(4)

        val iovsPtr = alloc.allocate(8)

        iovsPtr.storeInt(bufferPtr.address.toInt())
        (iovsPtr + 4).storeInt(bufferSize)

        val errno = fdRead(STDIN, iovsPtr.address.toInt(), 1, nreadPtr.address.toInt())
        if (errno != 0) throw Error("Error reading sign: $errno")
        println(nreadPtr.loadInt())
        bufferPtr.loadByte().toInt().toChar()
    }
}