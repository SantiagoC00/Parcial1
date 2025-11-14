//1
def myMethod(datos: List[Double]): Double = {
  val logs = datos.map(Math.log)                // Lista de logaritmos
  val promedioLog = logs.sum / logs.size        // Promedio de los logaritmos

  val sumaCuadrados = logs.map(x => {
    val d = x - promedioLog
    d * d
  }).sum                                        // Suma de (xi − promedio)^2

  Math.sqrt(sumaCuadrados / logs.size)          // Desviación estándar de logs
}
//2
def ajustarPrecios(
                    precios: List[Double],
                    politica: Double => Double
                  ): List[Double] = {
  precios.map(politica)
}
//3
def generadorIncrementador(incremento: Int): Int => Int = {
  def incrementar(x: Int): Int = x + incremento
  incrementar
}

