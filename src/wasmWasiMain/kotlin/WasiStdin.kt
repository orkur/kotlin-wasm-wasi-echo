import kotlin.wasm.unsafe.Pointer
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


    private const val READ_BUFFER_SIZE = 2048


    @OptIn(UnsafeWasmMemoryApi::class)
    private fun readChunk(iovsPtr: Pointer, nreadPtr: Pointer, bufferPtr: Pointer): String {
        val acc = StringBuilder()
        val errno = fdRead(STDIN, iovsPtr.address.toInt(), 1, nreadPtr.address.toInt())
        if (errno != 0) throw Error("Error reading text: $errno")
        val bytesRead = nreadPtr.loadInt()
        for (i in 0 until bytesRead) {
            val byte = (bufferPtr + i).loadByte()
            acc.append(byte.toInt().toChar())
        }
        return acc.toString()
    }

     @OptIn(UnsafeWasmMemoryApi::class)
     fun readAvailableText() : String = withScopedMemoryAllocator { alloc ->
        val bufferPtr = alloc.allocate(READ_BUFFER_SIZE)

        val nreadPtr = alloc.allocate(4)

        val iovsPtr = alloc.allocate(8)
        iovsPtr.storeInt(bufferPtr.address.toInt())
        (iovsPtr + 4).storeInt(READ_BUFFER_SIZE)
        val acc = StringBuilder()
        while (true) {
            val chunk = readChunk(iovsPtr, nreadPtr, bufferPtr)
            if (chunk.isEmpty()) break

            acc.append(chunk)
            if (chunk.endsWith('\n')) break
        }
        acc.toString()
    }
}