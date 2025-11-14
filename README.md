Pregunta 1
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
}
 

Pregunta 2
Transformación de calificaciones

En una asignatura universitaria se manejan listas de calificaciones numéricas que, antes de ser registradas oficialmente, deben pasar por un proceso de transformación que puede variar según la política del docente. Algunas veces se requiere redondear cada calificación, otras veces aplicar una bonificación, y en ocasiones disminuir ligeramente aquellas calificadas demasiado altas. Se desea crear una solución en la que exista una función capaz de recibir tanto la lista de calificaciones como la lógica específica de transformación que se quiera aplicar, de manera que dicha función pueda reutilizarse con diferentes políticas. La función deberá producir una nueva lista con las calificaciones ya transformadas según la política que se envíe al momento de usarla.

 

Pregunta 3
Transforme la función anónima a una función con nombre

val generadorSaludoAnonimo: String => (String => String) =
  (fraseBase: String) =>
    (nombre: String) =>
      s"$fraseBase, $nombre!”
