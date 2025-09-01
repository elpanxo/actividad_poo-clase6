class Drone (
    private val patente: String,
    private val capacidad: Double,
    private val peso: Double
) : TransporteCarga(){
    override fun descripcion(): String{
        return "Drone: $patente \nPeso: $peso \nCapacidad: $capacidad"
    }
    override fun costoEnvio(): Double {
        return (peso * 3) + 50
    }
}