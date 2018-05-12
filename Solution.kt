fun equalRange(a: IntArray, key: Int): IntRange? {
    fun bound(target: Long): Int {
        var low = 0
        var high = a.size
        while (low < high) {
            val mid = low + (high - low) / 2
            if (a[mid] < target) low = mid + 1 else high = mid
        }
        return low
    }
    val first = bound(key.toLong())
    if (first == a.size || a[first] != key) return null
    return first until bound(key.toLong() + 1)
}
fun minimumSpeed(piles: IntArray, hours: Int): Int {
    require(piles.isNotEmpty() && hours >= piles.size && piles.all { it > 0 })
    var low = 1
    var high = piles.max()
    while (low < high) {
        val speed = low + (high - low) / 2
        val needed = piles.sumOf { (1 + (it - 1) / speed).toLong() }
        if (needed <= hours) high = speed else low = speed + 1
    }
    return low
}

fun main() {
    println(minimumSpeed(intArrayOf(3,6,7,11), 8))
}
