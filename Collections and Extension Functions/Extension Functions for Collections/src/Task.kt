// TODO: Оголосіть fun List<Int>.sumOdd(): Int
fun List<Int>.sumOdd(): Int {
    var sum = 0
    for (n in this) {
        if (n % 2 != 0) sum += n
    }
    return sum
}