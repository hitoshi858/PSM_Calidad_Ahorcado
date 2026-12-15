# Juego del ahorcado (PSM Calidad)

Práctica de CMEPPS (Universidad de Huelva, curso 2026/2027). Juego del ahorcado en Java por consola, desarrollado de forma individual en dos incrementos y medido con PSM, Process Dashboard y GitHub.

## Versión 1.0

- El sistema elige una palabra al azar de una lista y la muestra con guiones.
- El jugador introduce letras y las acertadas aparecen en todas sus posiciones.
- Cada fallo dibuja una parte del ahorcado, hasta un máximo de 6.
- La partida termina con victoria al adivinar la palabra o con derrota al llegar a 6 fallos.

En esta versión, repetir una letra que no está en la palabra vuelve a contar como fallo (se corrige en la 1.1).

## Requisitos

- JDK 23 (es la versión configurada en el proyecto de NetBeans).

## Compilar y ejecutar

Con NetBeans: abrir la carpeta `Ahorcado` como proyecto y ejecutarlo (clase principal `ahorcado.Ahorcado`).

Desde la terminal, en la raíz del repositorio:

```
javac -encoding UTF-8 -d out Ahorcado/src/ahorcado/*.java
java -cp out ahorcado.Ahorcado
```

## Estructura

| Clase | Qué hace |
|---|---|
| `Ahorcado` | El `main`, el bucle de la partida y la consola |
| `Partida` | Reglas del juego: letras acertadas, fallos, victoria y derrota |
| `SelectorPalabras` | Elige la palabra al azar |
| `DibujoAhorcado` | El dibujo según los fallos |

Los diagramas de clases y de secuencia están en `clases.png` y `secuencia.png`.
