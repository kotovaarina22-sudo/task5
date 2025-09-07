fun main() {
    while (true) {
        print("Введите n: ")
        val n = readLine()?.toIntOrNull() ?: continue

        print("Введите x (основание): ")
        val x = readLine()?.toIntOrNull() ?: continue

        if (x <= 0 || n <= 0) {
            println("Ошибка: введите натуральные числа (больше 0)")
            continue
        }

        var y = 0
        var result = 1

        while (result < n) {
            y++
            result *= x
        }

        if (result == n) {
            println("Показатель степени y = $y")
        } else {
            println("Целочисленный показатель не существует")
        }
        return
    }
}