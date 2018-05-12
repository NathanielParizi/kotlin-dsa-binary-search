object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        check(equalRange(intArrayOf(1,2,2,3),2) == 1..2)
        check(equalRange(intArrayOf(),2) == null)
        check(minimumSpeed(intArrayOf(3,6,7,11),8) == 4)
        println("Tests passed")
    }
}
