class zakaz(val snatie: Double, var isPaid: Boolean = false, val zakazid: String) {
    fun market()
    {
        isPaid = true
        println("Заказ ${zakazid} оплачен")
    }
}