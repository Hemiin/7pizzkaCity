interface Drink {
    var coffeCount : Int
    var coffeCount1 : Int //Счетчик отказа от кофе
    var coffeePrice : Double
    var kostil_koffe : Int //Костыль для статистики о покупке пиццы и кофе одновременно
    var koffe: IntArray
    fun drinkSale()
}