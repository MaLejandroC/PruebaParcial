/*Pregunta 1 Transforme el siguiente método Java desarrollado de forma imperativa a una versión funcional utilizando Scala.

double myMethod(List datos) {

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
}*/

def myMethod(datos: List[Double]): Double = {

  // 1. Calcular la suma
  val suma = datos.sum

  // 2. Calcular el promedio
  val promedio = suma / datos.size

  // 3. Calcular suma de cuadrados de las diferencias
  val sumaCuadrados = datos.map(d => {
    val diferencia = d - promedio
    diferencia * diferencia
  }).sum

  // 4. Raíz de la varianza (desviación estándar)
  math.sqrt(sumaCuadrados / datos.size)
}





