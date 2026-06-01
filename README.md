# F1 Alonso: Carrera de Supervivencia 2D

## Descripción del Proyecto
"F1 Alonso: Carrera de Supervivencia 2D" es un juego de carreras en 2D donde los jugadores controlan un coche de Fórmula 1, tratando de sobrevivir en una pista llena de obstáculos y competidores. El objetivo es acumular la mayor cantidad de puntos posible mientras se evitan colisiones.

## Estructura del Proyecto
El proyecto está organizado de la siguiente manera:

```
F1Alonso-CarreraSupervivencia2D
├── src
│   └── main
│       └── java
│           └── com
│               └── f1alonso
│                   ├── Main.java
│                   ├── MotorJuego.java
│                   ├── EntidadVideojuego.java
│                   ├── GestorEntradas.java
│                   └── SistemaPuntuacion.java
├── pom.xml
├── .gitignore
└── README.md
```

## Clases Principales

- **Main.java**: Punto de entrada del juego. Inicializa el motor del juego y comienza el bucle del juego.
- **MotorJuego.java**: Contiene la lógica del motor del juego. Maneja el bucle del juego, actualiza las entidades y las renderiza en la consola.
- **EntidadVideojuego.java**: Define la clase de entidad del juego. Incluye propiedades como posición, velocidad y métodos para actualizar el estado de la entidad.
- **GestorEntradas.java**: Maneja la entrada del usuario. Captura eventos del teclado y los traduce en acciones para las entidades del juego.
- **SistemaPuntuacion.java**: Gestiona el sistema de puntuación. Realiza un seguimiento de la puntuación del jugador y proporciona métodos para actualizar y recuperar la puntuación.

## Requisitos
- Java JDK 11 o superior
- Maven para la gestión de dependencias

## Instrucciones para Ejecutar el Juego
1. Clona este repositorio en tu máquina local.
2. Navega a la carpeta del proyecto.
3. Ejecuta el siguiente comando para compilar el proyecto:
   ```
   mvn clean install
   ```
4. Para ejecutar el juego, utiliza el siguiente comando:
   ```
   mvn exec:java -Dexec.mainClass="com.f1alonso.Main"
   ```

## Características
- Jugabilidad simple y adictiva.
- Gráficos en consola.
- Sistema de puntuación para rastrear el rendimiento del jugador.
- Soporte para entrada de teclado.

¡Disfruta jugando "F1 Alonso: Carrera de Supervivencia 2D"!