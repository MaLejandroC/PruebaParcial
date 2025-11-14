/*Pregunta 3 Transforme la función anónima a una función con nombre

val generadorSaludoAnonimo: String => (String => String) = (fraseBase: String) => (nombre: String) => s"$fraseBase, $nombre!”*/


def generadorSaludo(fraseBase: String): String => String = {

  // Función interna con nombre
  def saludar(nombre: String): String = {
    s"$fraseBase, $nombre!"
  }

  // Retornamos la función interna
  saludar
}
