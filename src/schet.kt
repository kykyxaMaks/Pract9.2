data class schet(var balance: Double = 0.0)
{
    fun deposit(vnos: Double)
    {
        if (vnos>0) {
            balance= balance+vnos
        }
    }
    fun withdraw(snatie:Double)
    {
        if (snatie>0 && balance>= snatie)
        {
            balance = balance - snatie
        }
    }
}