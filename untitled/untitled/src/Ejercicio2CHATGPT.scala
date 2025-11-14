/*Pregunta 2
Transformación de calificaciones

En una asignatura universitaria se manejan listas de calificaciones numéricas que, antes de ser registradas
 oficialmente, deben pasar por un proceso de transformación que puede variar según la política del docente.
  Algunas veces se requiere redondear cada calificación, otras veces aplicar una bonificación, y en ocasiones
   disminuir ligeramente aquellas calificadas demasiado altas. Se desea crear una solución en la que exista una
   función capaz de recibir tanto la lista de calificaciones como la lógica específica de transformación que se
   quiera aplicar, de manera que dicha función pueda reutilizarse con diferentes políticas. La función deberá producir
    una nueva lista con las calificaciones ya transformadas según la política que se envíe al momento de usarla.
 */

/*PROMPT: Simplifica y compacta este código utilizando construcciones funcionales de Scala. Evita var, reemplaza el for
por transformaciones puras como map, y optimiza la implementación para que sea idiomática, concisa y libre de estados
mutables.
 */

def procesarCalificaciones(
                            calificaciones: List[Double],
                            politica: Double => Double
                          ): List[Double] =
  calificaciones.map(politica)

def redondear(nota: Double): Double =
  Math.round(nota).toDouble

def bonificar(nota: Double): Double =
  nota + 0.5

def disminuirAltas(nota: Double): Double =
  if nota > 9.0 then nota - 0.3 else nota

@main def ejecutar(): Unit =
  val notas = List(8.3, 9.7, 10.0, 7.9)

  println("Notas originales: " + notas)
  println("Redondeadas: " + procesarCalificaciones(notas, redondear))
  println("Bonificadas: " + procesarCalificaciones(notas, bonificar))
  println("Disminuidas: " + procesarCalificaciones(notas, disminuirAltas))



