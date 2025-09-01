class Camioneta (
    private val patente: String,
    private val capacidad: Double,
    private val peso: Double
) : TransporteCarga(){
    override fun descripcion(): String{
        return "Camioneta: $patente \nPeso: $peso \nCapacidad: $capacidad"
    }
    override fun costoEnvio(): Double {
        return (peso * 1.2) + 100
    }
}