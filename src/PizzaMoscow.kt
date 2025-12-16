class PizzaMoscow (
    neapolitanPizzaPrice: Double, romanPizzaPrice: Double,
    sicilianPizzaPrice: Double, tyroleanPizzaPrice: Double
) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice
), CheckPhoto {

    override var photoCount = 0
    override var photoCount1 = 0
    override var photoPrice = 0.0


    override fun showCheckPhoto() {
        println("У вас есть фотография чека?")
        println("1. Да\n2. Нет")
        when(readln()){
            "1" -> {
                photoCount ++
                photoPrice += 50
                println("Вам будет скидка 50 рублей с покупки")
            }
            "2" -> photoCount1 ++
        }
    }


    override fun neapolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Москве")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Москве")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Москве")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Москве")
    }


    override fun showStatistics() {
        val pizzaTotal = neapolitanPizzaCount + romanPizzaCount + sicilianPizzaCount +tyroleanPizzaCount
        println("Продано сиц.пицц: $sicilianPizzaCount")
        println("Продано неаоп.пицц: $neapolitanPizzaCount")
        println("Продано рим.пицц: $romanPizzaCount")
        println("Продано тир.пицц: $tyroleanPizzaCount")
        println("Всего продано: $pizzaTotal")

        val totalPhoto = photoCount + photoCount1
        if (totalPhoto > 0) {
            val photoPercentage = (photoCount.toDouble() / totalPhoto) * 100
            val noPhotoPercentage = (photoCount1.toDouble() / totalPhoto) * 100

            println("Показывали чек (в процентах) : $photoPercentage %")
            println("Не показывали чек (в процентах) : $noPhotoPercentage %")
            println("Сумма скидок : $photoPrice")

            val money = (neapolitanPizzaCount * neapolitanPizzaPrice) + (romanPizzaCount * romanPizzaPrice) +
                    (sicilianPizzaCount * sicilianPizzaPrice) + (tyroleanPizzaCount * tyroleanPizzaPrice) - (50 * photoCount)

            println("Всего заработано (с учетом скидок) : $money")
        }
    }
}