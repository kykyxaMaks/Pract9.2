class client(val ClientName: String, val schet: schet, var card: Card) {
    fun payzakaz(zakaz: zakaz): Boolean
    {
        println("Клиент $ClientName оплатил заказ ${zakaz.zakazid}")
        return if (card.pay(zakaz.snatie))
        {
            zakaz.market()
            true
        }
        else
        {
            false
        }
    }
}