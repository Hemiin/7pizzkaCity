class PizzaRyazan (
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto, Drink, Sauce {

    override var photoCount = 0
    override var photoCount1 = 0
    override var photoPrice = 0.0

    override var coffeCount = 0
    override var coffeCount1 = 0
    override var kostil_koffe = 0
    override var koffe = IntArray(4)

    override var CurryCount = 0
    override var ketchupCount = 0

    override fun showCheckPhoto() {
        println("У вас есть фотография чека?")
        println("1. Да\n2. Нет")
        when(readln()){
            "1" -> {
                photoCount ++
                photoPrice += 50
                println("Вам будет скидка 50 рублей с покупки\n")
            }
            "2" -> photoCount1 ++
        }
    }


    override fun drinkSale() {
        println("Хотите кофе за $coffeePrice?")
        println("1. Да\n2. Нет")
        when(readln()){
            "1" -> {
                coffeCount++
                print("Спасибо за покупку коффе у нас")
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

    override fun sauceSale() {
        println("\nВыберите соус\n1. Кетчуп - $ketchupSaucePrice руб. \n2. Карри - $CurrySaucePrice руб. \n3. Соус не нужен")
        when(readln()){
            "1" -> {
                ketchupCount++
                println("Добавлен кетчуп")
            }
            "2" -> {
                CurryCount++
                println("Добавлен карри")
            }
            "3" -> {
                println("Соус не добавлен")
            }
        }
    }
    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Рязани")
        kostil_koffe=1
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Рязани")
        kostil_koffe=2
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Рязани")
        kostil_koffe=3
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Рязани")
        kostil_koffe=4
    }


    override fun showStatistics() {
        val pizzaTotal = neapolitanPizzaCount + romanPizzaCount + sicilianPizzaCount +tyroleanPizzaCount
        println("Продано сиц.пицц: $sicilianPizzaCount")
        println("Продано неаоп.пицц: $neapolitanPizzaCount")
        println("Продано рим.пицц: $romanPizzaCount")
        println("Продано тир.пицц: $tyroleanPizzaCount")
        println("Всего продано пицц: $pizzaTotal")

        //Общая за пиццы
        val money = (neapolitanPizzaCount * neapolitanPizzaPrice) + (romanPizzaCount * romanPizzaPrice) +
                (sicilianPizzaCount * sicilianPizzaPrice) + (tyroleanPizzaCount * tyroleanPizzaPrice)

        val totalPhoto = photoCount + photoCount1
        if (totalPhoto > 0) {
            val photoPercentage = (photoCount.toDouble() / totalPhoto) * 100
            val noPhotoPercentage = (photoCount1.toDouble() / totalPhoto) * 100

            println("Показывали чек (в процентах) : $photoPercentage %")
            println("Не показывали чек (в процентах) : $noPhotoPercentage %")
            println("Сумма скидок : $photoPrice")
        }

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

            println("Выручка за кофе: ${coffeCount*coffeePrice}")

        }else {
            println("Кофе ещё не продавали")

        }
        val totalSauces = ketchupCount + CurryCount

        if (totalSauces > 0) {
            println("Продано кетчупа: $ketchupCount")
            println("Продано карри: $CurryCount")
            println("Всего продано соусов: $totalSauces")

            val ketchupMoney = ketchupCount * ketchupSaucePrice
            val curryMoney = CurryCount * CurrySaucePrice
            val totalSauce = ketchupMoney + curryMoney

            println("Выручка за кетчуп: $ketchupMoney руб.")
            println("Выручка за карри: $curryMoney руб.")
            println("Общая выручка за соусы: $totalSauce руб.")
        } else {
            println("Еще не было продаж соусов")
        }
        println("ВСЕГО продано: ${
            money-photoPrice+(coffeePrice*coffeCount)+totalSauces
        }")
    }
}