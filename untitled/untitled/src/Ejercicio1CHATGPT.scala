/*Pregunta 1
Transforme el siguiente método Java desarrollado de forma imperativa a una versión funcional utilizando Scala.

double myMethod(List<Double> datos) {

    double suma = 0.0;
    for (int i = 0; i < datos.size(); i++) {
        suma += datos.get(i);
    }
    double promedio = suma / datos.size();

    double sumaCuadrados = 0.0;
    for (int i = 0; i < datos.size(); i++) {
        double diferencia = datos.get(i) - promedio;
        sumaCuadrados += diferencia * diferencia;
    }

    return Math.sqrt(sumaCuadrados / datos.size());

    PROMPT: Quiero una versión mucho más simplificada y concisa de este código, preferiblemente usando un estilo
    funcional y evitando variables intermedias innecesarias. Por favor, explícame qué cambios hiciste y por qué,
    detallando cómo simplificaste cada parte y qué beneficios aporta cada cambio.
}*/

def myMethod(datos: List[Double]): Double =
  val promedio = datos.sum / datos.size
  math.sqrt(datos.map(d => (d - promedio) * (d - promedio)).sum / datos.size)

