import kotlin.random.Random

class Card(val cardNum: String= "****-****-****-${Random.nextInt(1000,9999)} ",
    val schet: schet)
{
    fun pay(snatie: Double): Boolean
    {
       return if (schet.balance >= snatie)
        {
            schet.balance = schet.balance - snatie
            println("Оплата прошла успешно")
            true
        }
        else
        {
            println("Оплата не прошла")
            false
        }
    }
}