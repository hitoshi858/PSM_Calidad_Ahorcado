# Juego del ahorcado (PSM Calidad)

Práctica de CMEPPS (Universidad de Huelva, curso 2026/2027). Juego del ahorcado en Java por consola, desarrollado de forma individual en dos incrementos y medido con PSM, Process Dashboard y GitHub.

## Versión 1.0 (contra el sistema)

- El sistema elige una palabra al azar de una lista y la muestra con guiones.
- El jugador introduce letras y las acertadas aparecen en todas sus posiciones.
- Cada fallo dibuja una parte del ahorcado, hasta un máximo de 6.
- La partida termina con victoria al adivinar la palabra o con derrota al llegar a 6 fallos.

## Versión 1.1 (competición entre dos jugadores)

- Al empezar se elige el modo: contra el sistema (el de la 1.0) o competición entre dos jugadores.
- La competición es al mejor de cinco partidas: gana el primero que llega a tres victorias.
- En cada partida un jugador propone la palabra sin que el rival la vea y el otro la adivina. Los papeles se cambian al acabar cada partida.
- Si el que adivina acierta, el punto es suyo; si no, es para el que propuso la palabra. Después de cada partida se muestra el marcador.
- Repetir una letra que ya se había dicho no consume un intento.

Para que la palabra no se vea al escribirla hay que ejecutar el juego en una terminal (cmd, PowerShell o la terminal de VS Code). En la ventana de salida de NetBeans no se puede ocultar, así que la pantalla se limpia después de escribirla.

## Requisitos

- JDK 23 (es la versión configurada en el proyecto de NetBeans).

## Compilar y ejecutar

Con NetBeans: abrir la carpeta `Ahorcado` como proyecto y ejecutarlo (clase principal `ahorcado.Ahorcado`).

Desde la terminal, en la raíz del repositorio:

```
javac -encoding UTF-8 -d out Ahorcado/src/ahorcado/*.java Ahorcado/test/ahorcado/*.java
java -cp out ahorcado.Ahorcado
```

## Pruebas de regresión

Comprueban que lo de la versión 1.0 sigue funcionando y prueban lo nuevo de la 1.1. Después de compilar:

```
java -cp out ahorcado.PruebasRegresion
```

Las pruebas de la versión 1.1 se ejecutan con `java -cp out ahorcado.PruebasV11`.

## Estructura

| Clase | Qué hace |
|---|---|
| `Ahorcado` | El `main`, el menú y el desarrollo de cada modo |
| `EntradaConsola` | Lee del teclado: opción, nombres, letras y la palabra secreta |
| `Partida` | Reglas de una partida: letras acertadas e intentadas, fallos, victoria y derrota |
| `ResultadoIntento` | Resultado de decir una letra: acierto, fallo o repetida |
| `Competicion` | Competición al mejor de cinco: papeles, marcador y ganador |
| `Jugador` | Nombre y partidas ganadas |
| `SelectorPalabras` | Elige la palabra al azar (modo contra el sistema) |
| `DibujoAhorcado` | El dibujo según los fallos |
| `PruebasRegresion` (en `test`) | Pruebas de la 1.0 y de la 1.1 |
| `PruebasV11` (en `test`) | Pruebas de la 1.1: letra repetida, competición, entrada y juego completo |

Los diagramas de clases y de secuencia están en `clases.png` y `secuencia.png`.
