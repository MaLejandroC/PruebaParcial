/*Pregunta 3
Transforme la función anónima a una función con nombre

val generadorSaludoAnonimo: String => (String => String) =
  (fraseBase: String) =>
    (nombre: String) =>
      s"$fraseBase, $nombre!”

PROMPT: Simplifica esta función que retorna otra función, eliminando funciones internas innecesarias y usando una
 sintaxis más concisa, manteniendo la misma funcionalidad.

*/

def generadorSaludo(fraseBase: String): String => String =
  nombre => s"$fraseBase, $nombre!"
