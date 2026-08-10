# Farmapp

Aplicación de escritorio de estudio de farmacología, desarrollada en **Java** con **Swing** (NetBeans / Ant). Todo el contenido está en español.

## Características

- **Inicio de sesión y registro**: los usuarios se guardan en `Users.txt` con formato `usuario,contraseña`.
- **Métodos de estudio**: cuatro formas de repasar los fármacos:
  - *Uso Terapéutico*
  - *Mecanismo de Acción*
  - *Estructura Química*
  - *Sistema Orgánico*
- **Estudiar de manera random**: selecciona aleatoriamente una categoría y un fármaco.
- **Quiz general**: 38 preguntas de opción múltiple en 5 paneles, con revisión de respuestas al final.
- **Look and Feel** personalizado con la librería **JTattoo**.

## Datos

Los fármacos se almacenan en archivos de texto con formato `farmaco|descripcion`:

| Archivo | Contenido |
|---|---|
| `Fterapeutico.txt` | Fármacos por uso terapéutico |
| `Fmecanismo.txt` | Fármacos por mecanismo de acción |
| `Fquimica.txt` | Fármacos por estructura química |
| `Forganico.txt` | Fármacos por sistema orgánico |
| `Users.txt` | Usuarios registrados |

La lógica también está embebida en `Logic.java` (HashMaps) con la opción de exportar los datos a los archivos de texto.

## Requisitos

- **JDK 21** (el proyecto compila con `javac.source`/`javac.target` = 21)
- **JTattoo 1.6.13** (`JTattoo-1.6.13.jar`) y **jcalendar 1.4** (`jcalendar-1.4.jar`) en el classpath
- NetBeans (recomendado, ya que los formularios usan el Form Editor) o Ant

## Compilar y ejecutar

Con [Apache Ant](https://ant.apache.org/):

```bash
ant clean jar
java -jar dist/Farmapp.jar
```

Asegúrate de que los JARs de JTattoo y jcalendar estén accesibles en el classpath en tiempo de ejecución, ya que no se empaquetan dentro del JAR.

Alternativamente, abre el proyecto en NetBeans y usa **Clean and Build** / **Run** (clase principal: `FarmaFrame`).

## Estructura del proyecto

```
src/
├── FarmaFrame.java       # Punto de entrada (JFrame principal)
├── Sesion.java           # Pantalla de inicio de sesión
├── Registro.java         # Pantalla de registro
├── Inicio.java           # Menú principal
├── MetClasificacion.java # Estudio por clasificación
├── MetRandom.java        # Estudio aleatorio
├── Quiz.java, QuizP1..P5 # Quiz general (5 paneles)
├── Respuestas.java, Resp1p1.java, Resp1p2.java  # Resultados
└── Logic.java            # Lógica y datos farmacológicos
```

## Licencia

Sin licencia especificada. Proyecto educativo.