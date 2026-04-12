#  Serpientes y Escaleras - Dragon Ball Edition

## 1. Descripción del proyecto

Este proyecto consiste en una implementación del clásico juego **Serpientes y Escaleras**, desarrollado en **Java con JavaFX**, con una temática inspirada en Dragon Ball.

El juego permite a varios jugadores competir en un tablero de 100 casillas. Los jugadores avanzan según el resultado de un dado (representado por las esferas del dragón).

- Si un jugador cae en una **escalera**, avanza a una posición superior.
- Si cae en una **serpiente**, retrocede a una posición inferior.
- Gana el primer jugador que llegue exactamente a la casilla 100.

---

## 2. Funcionalidades implementadas

- Menú principal con selección de número de jugadores
- Tablero gráfico con imagen
- Movimiento de fichas animado paso a paso
- Sistema de turnos entre jugadores
- Dado animado con imágenes (esferas del dragón)
- Panel lateral con información del juego
- HUD inferior con mensajes
- Detección de victoria
- Sistema de serpientes y escaleras funcional

 Pendiente (opcional/mejoras):

- Sonidos y música (puede presentar problemas según la versión de Java)
- Animaciones avanzadas
- Historial de jugadas

---

## 3. Requisitos previos

Para ejecutar el proyecto se necesita:

- **Java JDK 21 o superior** (recomendado JDK 21)
- **JavaFX SDK 21 o superior**
- IDE recomendado:

  - Visual Studio Code
  - IntelliJ IDEA
  - Eclipse

---

## 4. Cómo ejecutar el proyecto

###  Opción 1: Desde un IDE

1. Abrir el proyecto en el IDE
2. Configurar JavaFX (agregar la librería al proyecto)
3. Ejecutar la clase `Main.java`

---

###  Opción 2: Desde consola

1. Compilar:

```
javac --module-path "ruta/javafx/lib" --add-modules javafx.controls,javafx.fxml *.java
```

2. Ejecutar:

```
java --module-path "ruta/javafx/lib" --add-modules javafx.controls,javafx.fxml Main
```

---

## 5. Estructura del proyecto

```
src/
├── Main.java             # Clase principal, interfaz y escenas
├── GameController.java   # Lógica del juego (turnos, movimientos)
├── Player.java           # Modelo de jugador
├── Dice.java             # Lógica del dado animado
└── image/                # Recursos (tablero, esferas, fondo)
```

### Descripción:

- **Main**: Maneja el menú y la interfaz gráfica.
- **GameController**: Controla la lógica del juego (movimientos y reglas).
- **Player**: Representa a cada jugador.
- **Dice**: Simula el dado con animación.

---

## 6. Decisiones de diseño

- Se utilizó **JavaFX** para crear una interfaz gráfica interactiva.
- Se separó la lógica del juego (`GameController`) de la interfaz (`Main`) para mejor organización.
- Se utilizó `Timeline` para animar el dado.
- Se utilizó `TranslateTransition` para mover las fichas suavemente.
- Se implementó `BorderPane` para organizar la interfaz en:

  - Centro → tablero
  - Derecha → panel de control
  - Abajo → HUD de información
- Se usaron imágenes personalizadas para mejorar la experiencia visual con temática de Dragon Ball.

---

## 7. Autor

**Nombre:** Anthony Fabian Belliard
**Fecha:** (12/4/2026)
