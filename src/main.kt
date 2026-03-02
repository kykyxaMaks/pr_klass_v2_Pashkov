import java.lang.NumberFormatException

fun main()
{
    try {
        var cars = ArrayList<Car>()
        println("Сколько авто хотите занести")
        val count = readln()!!.toInt()
        for (i in 1..count)
        {
            println("Авто №$i")
            val car = Car()
            car.info()
            cars.add(car)
        }
        println("----Список авто----")
        for (car in cars)
        {
            car.out()
            car.Proverkaone()
            car.Proverkatwo()
            car.Fuel()
        }







}catch (e:NumberFormatException)
{
    println("Ошибка")
}

}