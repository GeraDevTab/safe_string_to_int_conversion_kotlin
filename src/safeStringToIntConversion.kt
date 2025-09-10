fun main() {
    val str = "agc"
    val num = str.toIntOrNull()
    println(num ?: "Invalid number")
}