Sistema de Gestión y Validación de Registros Escolares
Descripción
Este proyecto fue desarrollado en Java utilizando el entorno de desarrollo IntelliJ IDEA. El sistema permite la gestión y validación de registros de alumnos,  almacenando información  de expedientes estudiantiles.
El programa tiene como objetivo aplicar conceptos fundamentales de la programación orientada a objetos mediante el uso de clases y objetos, así como el manejo de arreglos para organizar la información de múltiples estudiantes.

Flujo del Programa
El sistema sigue el siguiente flujo general:
1.Inicio del programa
oSe ejecuta la aplicación desde IntelliJ IDEA.
oEl sistema arroja la pantalla de inicio del sistema escolar: registro de alumno, consulta de matricula, lista de expedientes activos, elimiar alumno por matricula y salir.
oSe selecciona la opcion deceada y se inicializan las estructuras de datos para realizar la accion requerida con los registros de alumnos.
2.Captura de información
oEl usuario ingresa los datos correspondientes al alumno.
oMatricula
oNombre completo
oCorreo institucional
oSemestre
oPromedio
oBeca
oTurno

3.Validación de datos
oSe verifica que los campos obligatorios no estén vacíos.
oSe validan rangos permitidos para valores numéricos.
oSe comprueba que los formatos ingresados sean correctos.
oSe detectan posibles inconsistencias en los registros.
4.Creación del expediente
oLos datos validados se almacenan dentro de un objeto de tipo Alumno.
oEl objeto se agrega al arreglo o estructura contenedora del sistema.
5.Gestión de registros
oEl sistema permite consultar, mostrar o eliminar la información almacenada.
oSe recorren los arreglos para acceder a los registros existentes.
6.Generación de resultados
oSe muestran los datos capturados y validados.
oSe informa al usuario si existen errores o inconsistencias en la información.
7.Finalización
oEl programa concluye una vez realizadas las operaciones solicitadas.

Descripción de los pasos que sigue el programa
1. Definición de estructuras y tipos de datos
Se crean clases que representan a los alumnos y sus expedientes, utilizando tipos primitivos adecuados para cada atributo.
Ejemplos:
int para número de matrícula.
double para promedios o calificaciones.
boolean para indicar si un alumno está activo.
char para representar categorías o estados específicos.
2. Registro de alumnos
El usuario proporciona la información requerida para registrar a cada estudiante dentro del sistema.
3. Validación de información
Antes de almacenar los datos, el programa verifica:
Campos obligatorios.
Rangos válidos.
Formatos correctos.
Coherencia entre los datos ingresados.
4. Almacenamiento
Los registros válidos son guardados dentro de arreglos o estructuras contenedoras para facilitar su consulta y administración.
5. Consulta y visualización
El sistema muestra la información almacenada de manera organizada para su revisión.
6. Resultados finales
Se presentan los registros procesados y los mensajes correspondientes a validaciones exitosas o errores detectados.

Cómo ejecutar el programa
Requisitos
Java JDK 8 o superior.
IntelliJ IDEA (Community o Ultimate Edition).
Pasos para la ejecución
1.Clonar el repositorio:
git clone https://github.com/ernesto43749-stack/ValidadorRegistro
1.Abrir el proyecto en IntelliJ IDEA.
2.Verificar que el JDK esté configurado correctamente.
3.Localizar la clase principal que contiene el método:
 Main.java
1.Ejecutar el proyecto seleccionando la opción Run de IntelliJ IDEA.

Resultados esperados
Al ejecutar el programa, se espera que:
El sistema solicite o procese la información de los alumnos.
Los datos ingresados sean validados automáticamente.
Se detecten registros incompletos o inválidos.
Los alumnos válidos sean almacenados correctamente en la estructura de datos.
Se muestren los registros registrados dentro del sistema.
Se generen mensajes informativos para confirmar operaciones exitosas o reportar errores de validación.
Ejemplo de salida
=== SISTEMA ESCOLAR DE EXPEDIENTES ===
1. Registrar alumno
2. Consultar alumno por matricula
3. Listar expedientes activos
4. Eliminar alumno por matricula
5. Salir
Seleccione una opcion: 
