class Car {
    var marka: String = " "
    var power: Int = 0
    var price: Double = 0.0

   fun info()
   {
       println("Введите марку авто")
       marka = readln()

       println("Введите мощность авто")
       power = readln()!!.toInt()

       println("Введите цену авто")
       price = readln()!!.toDouble()
   }
   fun Proverkaone()
   {
       if (power>400)
       {
           println("$marka мощное авто")
       }
       else if (power>200)
       {
           println("$marka среднее по мощности авто")
       }
       else if (power<200)
       {
           println("$marka слабое по мощности авто")
       }
   }
    fun  Proverkatwo()
    {
        if (price>1000000)
        {
            println("$marka Дорогой авто")
        }
        else if (price>500000)
        {
            println("$marka среднее по цене авто")
        }
        else if (price<500000)
        {
            println("$marka дешевое авто")
        }
    }
    fun Fuel()
    {
        val benzin = 3 + 0.05*power
        println("$marka расход топлива $benzin/100 км")
    }
    fun out()
    {
        println("Марка: $marka")
        println("Мощность: $power")
        println("Цена: $price")
    }
}
