// Basic port scanner in Kotlin
import java.net.Socket

fun scanPort(host: String, port: Int): Boolean {
    return try {
        Socket(host, port).close()
        true
    } catch (e: Exception) {
        false
    }
}

fun main() {
    val host = "192.168.1.1"
    for (port in 1..1024) {
        if (scanPort(host, port)) {
            println("Port $port is open")
        }
    }
}