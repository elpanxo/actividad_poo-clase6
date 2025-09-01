class Camion (
    private val patente: String,
    private val capacidad: Double,
    private val peso: Double
) : TransporteCarga(){
    override fun descripcion(): String{
        return "Camion: $patente \nPeso: $peso \nCapacidad: $capacidad"
    }
    override fun costoEnvio(): Double {
        return (peso * 1.5) + (capacidad * 0.5)
    }
}