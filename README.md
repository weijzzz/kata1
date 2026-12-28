# Kata 1 – IntelliJ IDEA y flujo básico con Git/GitHub

## Objetivo
Microproyecto Java para practicar el uso de IntelliJ IDEA (crear, ejecutar,
navegar, depurar y refactorizar) y el flujo básico de Git y GitHub.
El programa crea tareas, calcula los días que faltan para su fecha límite y
muestra el resultado. La kata se ha repetido tres veces con el mismo alcance.

## Requisitos
- JDK 25 o superior (desarrollado con JDK 27; el `pom.xml` usa release 25).
- Maven (basta con el que incluye IntelliJ IDEA).
- Sin dependencias externas.

## Compilar y ejecutar
Desde IntelliJ IDEA: **File > Open**, elegir la carpeta del repositorio y
ejecutar `software.ulpgc.katas.Main`.

Desde la terminal, solo con el JDK:

```
javac -d out src/main/java/software/ulpgc/katas/*.java
java -cp out software.ulpgc.katas.Main
```

Salida esperada (las fechas cambian según el día de ejecución; los días
restantes son siempre 7 y -3):

```
Entregar la kata 1 vence el 2027-01-04. Días restantes: 7
Leer el enunciado vence el 2026-12-25. Días restantes: -3
Error controlado: El título no puede estar vacío
```

## Estructura
- `src/main/java/software/ulpgc/katas/Task.java`: entidad de dominio (record)
  con título y fecha límite. Sus campos son `private final`. El constructor
  compacto valida los datos y `daysLeft()` es el método derivado: devuelve un
  número negativo si la tarea está vencida.
- `src/main/java/software/ulpgc/katas/Main.java`: punto de entrada. Solo crea
  objetos, invoca sus métodos y muestra el resultado.

## Flujo Git y GitHub
- Rama principal: `main` (versión final evaluable).
- Rama de trabajo: `develop`.
- En cada repetición: clonar el repositorio, trabajar en `develop` con commits
  pequeños (prefijo `repN:`), integrar en `main`, hacer push de ambas ramas y
  crear la etiqueta `repN`.
- La repetición 1 se integró con fast-forward. Desde la repetición 2 se usa
  `git merge --no-ff develop` para que la integración quede visible.
- En la repetición 3 el flujo se hizo desde la interfaz de IntelliJ IDEA.

## Repeticiones
| Repetición | Entidad / método | Variación | Problemas | Etiqueta |
|---|---|---|---|---|
| Clase (guiada) | Person / age | Hecha en clase con el profesor | – | – |
| 1 | Person / age | Period y validación | Ninguno | rep1 |
| 2 | Employee / yearsOfService | Otra entidad | Ninguno | rep2 |
| 3 | Task / daysLeft | Otro cálculo (ChronoUnit) | Ninguno | rep3 |

El código de cada repetición se conserva en su etiqueta.

## Atajos de IntelliJ utilizados
| Atajo | Acción |
|---|---|
| Alt+Insert | Crear paquete, clase o record |
| Alt+Enter | Importar clases y aplicar correcciones |
| main / sout + Tab | Generar el método main y println |
| Ctrl+N / Ctrl+E / Ctrl+B | Buscar clase / archivos recientes / ir a la definición |
| Ctrl+W | Ampliar la selección |
| Ctrl+Alt+L / Ctrl+Alt+O | Dar formato / organizar imports |
| Ctrl+F9 | Compilar el proyecto |
| Shift+F10 / Shift+F9 | Ejecutar / depurar |
| Shift+F6 | Renombrar (refactorización) |
| Ctrl+Alt+M | Extraer método |
| Ctrl+F8 | Poner o quitar un breakpoint |
| F8 / F7 / F9 | Step Over / Step Into / Resume |
| Alt+F8 | Evaluar una expresión |
| Ctrl+K / Ctrl+Shift+K | Commit / push |

## Verificación
- Ejecutado desde IntelliJ y desde la configuración de ejecución guardada.
- Breakpoints en el constructor y en `daysLeft()`:

![Depuración](docs/depuracion.png)

- Refactorización con Shift+F6: método `printTask` -> `printSummary`.
- Casos de borde: una tarea vencida devuelve días negativos y un título vacío
  lanza una `IllegalArgumentException` controlada.
- Comprobación en una carpeta limpia:

```
git clone https://github.com/weijzzz/kata1.git kata1-verificacion
cd kata1-verificacion
javac -d out src/main/java/software/ulpgc/katas/*.java
java -cp out software.ulpgc.katas.Main
```

## Vídeo
Pendiente.

## Notas sobre el JDK
El `pom.xml` de la versión de clase usaba source/target 27. Se cambió a
release 25 para que compile con cualquier JDK 25 o superior.25 o superior.