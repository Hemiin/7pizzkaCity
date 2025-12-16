class PizzaPeter (
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), Drink {
    override var coffeCount = 0
    override var coffeCount1 = 0
    override var kostil_koffe = 0
    override var koffe = IntArray(4)


    override fun drinkSale() {
        println("Вы будете кофе?")
        println("1. Да\n2. Нет")
        when(readln()){
            "1" -> {
                coffeCount++
                print("С вас 30 рублей")
                when(kostil_koffe){
                    1 -> koffe[0]++
                    2 -> koffe[1]++
                    3 -> koffe[2]++
                    4 -> koffe[3]++
                }
            }
            "2" -> {
                coffeCount1++
                kostil_koffe=0
            }
        }
    }

    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Санкт-Петербурге")
        kostil_koffe=1
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге")
        kostil_koffe=2
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге")
        kostil_koffe=3
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге")
        kostil_koffe=4
    }


    override fun showStatistics() {
        val pizzaTotal = neapolitanPizzaCount + romanPizzaCount + sicilianPizzaCount +tyroleanPizzaCount
        println("Продано сиц.пицц: $sicilianPizzaCount")
        println("Продано неаоп.пицц: $neapolitanPizzaCount")
        println("Продано рим.пицц: $romanPizzaCount")
        println("Продано тир.пицц: $tyroleanPizzaCount")
        println("Всего продано пицц: $pizzaTotal")

        val money = (neapolitanPizzaCount * neapolitanPizzaPrice) + (romanPizzaCount * romanPizzaPrice) +
                (sicilianPizzaCount * sicilianPizzaPrice) + (tyroleanPizzaCount * tyroleanPizzaPrice)
        //COFFEE BLOCK

        val totalCoffe = coffeCount + coffeCount1
        if (coffeCount > 0) {
            val coffeePercentage = (coffeCount.toDouble() / totalCoffe) * 100
            val noCoffeePercentage = (coffeCount1.toDouble() / totalCoffe) * 100

            println("Взяли кофе: $coffeCount (${"%.1f".format(coffeePercentage)}%)")
            println("Не взяли кофе: $coffeCount1 (${"%.1f".format(noCoffeePercentage)}%)")

            val maxEntry = koffe.withIndex().maxByOrNull { it.value }
            val maxIndex = maxEntry?.index
            val maxValue = maxEntry?.value

            val pizzaplusCoffeee = when (maxIndex){
                0 -> "Неаполитанской"
                1 -> "Римской"
                2 -> "Сицилийской"
                3 -> "Тирольской"
                else -> ""
            }

            val m = maxValue!!.toDouble()/totalCoffe.toDouble() *100

            println("Чаще всего кофе брали с $pizzaplusCoffeee пиццей\nЦелых $maxValue раз(а) или же ${"%.1f".format(m)}%")

            println("Выручка за пиццы: $money")
            println("Выручка за кофе: ${coffeCount*coffeePrice}")
            println("Всего заработано: ${money+(coffeePrice*coffeCount)}")
        }else {
            println("Кофе ещё не продавали")
            println("Выручка за пиццы: $money\nВсего заработано: $money")

        }
    }
}