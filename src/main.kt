fun registrarTransporte(
    tipo: String,
    patente: String,
    peso: Double,
    capacidad: Double
): Result<TransporteCarga> {
    return try {
        if (patente.isBlank()) {
            return Result.failure(Exception("La patente no puede estar vacía"))
        }
        if (peso <= 0 || capacidad <= 0) {
            return Result.failure(Exception("Peso y capacidad deben ser mayores a 0."))
        }
        if (peso > capacidad) {
            return Result.failure(Exception("El peso excede la capacidad permitida"))
        }

        val transporte = when (tipo.lowercase()) {
            "Camion" -> Camion(patente, peso, capacidad)
            "Camioneta" -> Camioneta(patente, peso, capacidad)
            "Drone" -> Drone(patente, peso, capacidad)
            else -> return Result.failure(Exception("Tipo de transporte no válido."))
        }
        Result.success(transporte)
    }catch (e: Exception){
        Result.failure(e)
    }
}

fun main(){
    val transportes = ArrayList<TransporteCarga>()

    try {
        println("Ingrese tipo de transporte: ")
        val tipo = readLine() ?: ""

        println("Ingrese la patente: ")
        val patente = readLine() ?: ""

        println("Ingrese el peso (kg): ")
        val peso = readLine()?.toDoubleOrNull() ?: NumberFormatException("Debe contener solo números.")

        println("Ingrese capacidad máxima (kg): ")
        val capacidad = readLine()?.toDoubleOrNull() ?: throw NumberFormatException("Debe contener solo números.")

        registrarTransporte(tipo, patente, peso as Double, capacidad)
            .onSuccess {
                println("Transporte registrado correctamente.")
                transportes.add(it)
            }
            .onFailure {
                println("Error: ${it.message}")
            }
    } catch (e: NumberFormatException){
        println("Error: ingrese un número válido ${e.message}")
    } catch (e: Exception){
        println("Error inesperado: ${e.message}")
    }

    println("Registra un segundo vehículo")
    registrarTransporte("Camioneta", "XYZ789", 1200.0, 2000.0)
        .onSuccess {
            println("Transporte registrado correctamente.")
            transportes.add(it)
        }
        .onFailure {
            println("Error: ${it.message}")
        }

    if (transportes.isEmpty()){
        println("No hay transportes válidos registrados.")
    } else {
        transportes.forEach {
            try {
                println("${it.descripcion()} \nCosto envio: $${"%.2f".format(it.costoEnvio())}")
            } catch (e: Exception) {
                println("Error al calcular costo: ${e.message}")
            }
        }
    }
}