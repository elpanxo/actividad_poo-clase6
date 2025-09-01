abstract class TransporteCarga {
    abstract fun descripcion(): String
    open fun costoEnvio(): Double = 0.0
}