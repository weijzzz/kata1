# Kata 1 – IntelliJ IDEA y flujo básico con Git/GitHub

## Objetivo
Microproyecto Java para practicar el uso de IntelliJ IDEA (crear, ejecutar,
navegar, depurar y refactorizar) y el flujo básico de Git y GitHub.
El programa crea una persona, calcula su edad y muestra el resultado.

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

Salida esperada (la edad depende de la fecha de ejecución):

```
Lucía nació el 2005-06-19 y tiene 21 años
Error controlado: La fecha de nacimiento no es válida
```

## Estructura
- `src/main/java/software/ulpgc/katas/Person.java`: entidad de dominio (record)
  con nombre y fecha de nacimiento. Sus campos son `private final`. El
  constructor compacto valida los datos y `age()` es el método derivado.
- `src/main/java/software/ulpgc/katas/Main.java`: punto de entrada. Solo crea
  objetos, invoca sus métodos y muestra el resultado.

## Flujo Git y GitHub
- Rama principal: `main` (versión final evaluable).
- Rama de trabajo: `develop`.
- En cada repetición: clonar el repositorio, trabajar en `develop` con commits
  pequeños (prefijo `repN:`), integrar en `main` con
  `git merge --no-ff develop`, hacer push de ambas ramas y crear la etiqueta
  `repN`.

## Repeticiones
| Repetición | Entidad / método | Variación | Problemas | Etiqueta |
|---|---|---|---|---|
| Clase (guiada)  | Person / age | Hecha en clase con el profesor | – | – |
| 1  | Person / age | Period y validación | Ninguno | rep1 |

## Atajos de IntelliJ utilizados
| Atajo | Acción |
|---|---|
| Alt+Insert | Crear paquete, clase o record |
| Alt+Enter | Importar clases y aplicar correcciones |
| main / sout + Tab | Generar el método main y println |
| Ctrl+F9 | Compilar el proyecto |
| Shift+F10 / Shift+F9 | Ejecutar / depurar |
| Shift+F6 | Renombrar (refactorización) |
| Ctrl+Alt+M | Extraer método |
| Ctrl+F8 | Poner o quitar un breakpoint |
| F8 / F7 / F9 | Step Over / Step Into / Resume |
| Alt+F8 | Evaluar una expresión |

## Verificación
- Ejecutado desde IntelliJ y desde la configuración de ejecución guardada.
- Breakpoints en el constructor y en `age()`:

![Depuración](docs/depuracion.png)

- Refactorización con Shift+F6: `birthday` -> `birthDate`.
- Caso de borde: una fecha de nacimiento futura lanza una
  `IllegalArgumentException` controlada.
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
release 25 para que compile con cualquier JDK 25 o superior.