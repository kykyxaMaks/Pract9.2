import schet
import Card
import  client
import  zakaz
import kotlin.random.Random

fun main()
{
    try {
        println("Введите имя клиента")
        val ClientName: String = readln()
        println("Имя клиента: $ClientName")

        println("Ввыедите Начальный баланс счета")
        var balance = readln()!!.toDouble()
        println("Начальный баланс счета = $balance")

        val schet = schet(balance)
        val card = Card(schet = schet)
        val client = client(ClientName, schet, card)

        println("--- Создание заказа ---")
        print("Введите сумму заказа: ")
        val orderAmount = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        val orderId = "ZAK-${Random.nextInt(100, 999)}"

        val zakaz = zakaz(snatie = orderAmount, zakazid = orderId)

        println("Создан заказ:")
        println("ID заказа: ${zakaz.zakazid}")
        println("Сумма заказа: ${zakaz.snatie}")

        println("--- Оплата заказа ---")
        val result = client.payzakaz(zakaz)

        if (result) {
            println("Заказ успешно оплачен!")
        } else {
            println("Не удалось оплатить заказ")
        }

        println("Текущий баланс счета: ${client.schet.balance}")

    }catch (e:NumberFormatException)
    {
        println("Ошибка")
    }

}