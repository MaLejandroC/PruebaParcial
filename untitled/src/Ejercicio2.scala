/*Pregunta 2 Transformación de calificaciones

En una asignatura universitaria se manejan listas de calificaciones numéricas que, antes de ser 
registradas oficialmente, deben pasar por un proceso de transformación que puede variar según la 
política del docente. Algunas veces se requiere redondear cada calificación, otras veces aplicar 
una bonificación, y en ocasiones disminuir ligeramente aquellas calificadas demasiado altas. 
Se desea crear una solución en la que exista una función capaz de recibir tanto la lista de 
calificaciones como la lógica específica de transformación que se quiera aplicar, de manera 
que dicha función pueda reutilizarse con diferentes políticas. La función deberá producir una 
nueva lista con las calificaciones ya transformadas según la política que se envíe al momento de usarla.*/


def procesarCalificaciones(
                            calificaciones: List[Double],
                            politica: Double => Double
                          ): List[Double] = {

  var nuevaLista: List[Double] = List()

  for (nota <- calificaciones) {
    val notaTransformada = politica(nota)
    nuevaLista = nuevaLista :+ notaTransformada
  }

  nuevaLista
}

def redondear(nota: Double): Double = {
  val resultado = Math.round(nota).toDouble
  resultado
}

def bonificar(nota: Double): Double = {
  val resultado = nota + 0.5
  resultado
}

def disminuirAltas(nota: Double): Double = {
  if (nota > 9.0) {
    val nuevaNota = nota - 0.3
    nuevaNota
  } else {
    nota
  }
}

@main def ejecutar(): Unit = {
  val notas: List[Double] = List(8.3, 9.7, 10.0, 7.9)

  val notasRedondeadas = procesarCalificaciones(notas, redondear)
  val notasBonificadas = procesarCalificaciones(notas, bonificar)
  val notasDisminuidas = procesarCalificaciones(notas, disminuirAltas)

  println("Notas originales: " + notas)
  println("Redondeadas: " + notasRedondeadas)
  println("Bonificadas: " + notasBonificadas)
  println("Disminuidas: " + notasDisminuidas)
}
