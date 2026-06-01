# F1 Alonso: Carrera de Supervivencia 2D

F1 Alonso: Carrera de Supervivencia 2D

--1. Descripción y temática

F1 Alonso: Carrera de Supervivencia 2D es un proyecto Java que simula la lógica interna de un videojuego básico de carreras en 2D.
El jugador controla a Fernando Alonso en una pista representada mediante coordenadas. Durante la partida debe esquivar obstáculos y recoger premios para sumar puntos.
El objetivo no es crear un videojuego completo con gráficos, sino implementar un motor básico por consola que permita probar estados, entidades, movimientos, colisiones, puntuación y guardado rápido.
________________________________________
--2. Arquitectura del software

El proyecto usa una estructura orientada a objetos sencilla y respeta el límite máximo de clases indicado en el enunciado.

Se utilizan 5 clases:

Clase	Función
Main	Ejecuta la simulación por consola.
MotorJuego	Controla el estado del juego, las entidades, las colisiones y el guardado rápido.
EntidadVideojuego	Representa a Fernando Alonso, premios, bonus y obstáculos.
GestorEntradas	Simula los comandos del jugador.
SistemaPuntuacion	Gestiona la puntuación de la partida.
No se crean clases separadas para jugador, premios u obstáculos. Todos esos elementos se representan con EntidadVideojuego mediante el atributo tipo.
______________________________________
--3. Funcionamiento general

El juego comienza en estado MENU.

Cuando se inicia la partida, el estado cambia a JUGANDO. El motor crea a Fernando Alonso y varias entidades en la pista:
•	Trofeo: suma puntos.
•	Estrella de velocidad: suma puntos como bonus.
•	Neumático suelto: resta energía.
•	Mancha de aceite: obstáculo.

El jugador se mueve con comandos simulados: ARRIBA, ABAJO, IZQUIERDA, DERECHA y ACCION.
En cada actualización, el motor comprueba las colisiones:

•	Si Fernando Alonso recoge un premio, suma puntos.
•	Si choca con un obstáculo, pierde energía.
•	Si la energía llega a 0, el estado cambia a GAME_OVER.
________________________________________
--4. Funcionalidades implementadas

Funcionalidades básicas
•	Iniciar partida.
•	Pausar partida.
•	Reanudar partida.
•	Forzar GAME_OVER.
•	Añadir entidades.
•	Eliminar entidades inactivas.
•	Simular entradas del jugador.
•	Actualizar el juego por consola.

Funcionalidades avanzadas elegidas
1.	Detector de colisiones simple
Comprueba si dos entidades coinciden en la misma zona usando x, y, w y h.
2.	Guardado rápido simulado
Genera un texto tipo JSON con el estado actual de la partida.
Ejemplo:
{"estado":"JUGANDO","puntuacion":50,"jugador":"Fernando Alonso","x":3,"y":0,"energia":80}
________________________________________
--5. Diagrama de clases UML

classDiagram
    class Main {
        +main(String[] args) void
    }

    class MotorJuego {
        -estado String
        -entidades ArrayList~EntidadVideojuego~
        -jugador EntidadVideojuego
        -sistemaPuntuacion SistemaPuntuacion
        +iniciarPartida() void
        +pausarPartida() void
        +reanudarPartida() void
        +forzarGameOver() void
        +actualizar() void
        +agregarEntidad(EntidadVideojuego entidad) void
        +eliminarEntidadesInactivas() void
        +comprobarColisiones() void
        +generarGuardadoRapido() String
        +getJugador() EntidadVideojuego
        +getEstado() String
    }

    class EntidadVideojuego {
        -nombre String
        -tipo String
        -x int
        -y int
        -w int
        -h int
        -energia int
        -imagen String
        -activa boolean
        +mover(int dx, int dy) void
        +recibirDanio(int cantidad) void
        +desactivar() void
        +colisionaCon(EntidadVideojuego otraEntidad) boolean
    }

    class GestorEntradas {
        +procesarComando(String comando, EntidadVideojuego jugador) void
        +desplazarEntidad(EntidadVideojuego entidad, String direccion) void
        +pulsarBotonAccion() void
    }

    class SistemaPuntuacion {
        -puntuacion int
        +sumarPuntos(int puntos) void
        +restarPuntos(int puntos) void
        +getPuntuacion() int
        +reiniciarPuntuacion() void
    }

    Main --> MotorJuego
    Main --> GestorEntradas
    MotorJuego --> EntidadVideojuego
    MotorJuego --> SistemaPuntuacion
    GestorEntradas --> EntidadVideojuego
________________________________________
--6. Diagrama de casos de uso UML

flowchart LR
    Jugador((Jugador))

    CU1[Iniciar carrera]
    CU2[Mover a Fernando Alonso]
    CU3[Recoger premio]
    CU4[Chocar con obstáculo]
    CU5[Pausar partida]
    CU6[Reanudar partida]
    CU7[Generar guardado rápido]
    CU8[Finalizar partida]

    Jugador --> CU1
    Jugador --> CU2
    Jugador --> CU3
    Jugador --> CU4
    Jugador --> CU5
    Jugador --> CU6
    Jugador --> CU7
    Jugador --> CU8
________________________________________
--7. Casos de uso

CU-01 Iniciar carrera
Campo	Descripción
Nombre	CU-01 Iniciar carrera

Objetivo	
Comenzar una nueva partida.

Actor Principal	
Jugador

Precondiciones	
El juego está en estado MENU.

Flujo Principal	
1. El jugador inicia la carrera. 2. El motor cambia a JUGANDO. 3. Se reinicia la puntuación. 4. Se crean Fernando Alonso, premios y obstáculos.

Flujos Alternativos	
Si había entidades anteriores, se eliminan antes de iniciar la nueva partida.

Postcondiciones	
La partida queda iniciada y lista para actualizarse.

Reglas de Negocio	
No debe mezclarse una partida nueva con entidades de una partida anterior.
CU-02 Resolver colisión con premio u obstáculo
Campo	Descripción
Nombre	CU-02 Resolver colisión con premio u obstáculo

Objetivo	
Detectar una colisión y aplicar su consecuencia.

Actor Principal	
Jugador

Precondiciones	
La partida está en estado JUGANDO y las entidades están activas.

Flujo Principal	
1. El jugador mueve a Fernando Alonso. 2. El motor actualiza la partida. 3. Se comprueban colisiones. 4. Si toca un premio, suma puntos. 5. Si toca un obstáculo, pierde energía. 6. La entidad se desactiva.
Flujos Alternativos	Si no hay colisión, solo se muestra el estado actual. Si la energía llega a 0, se pasa a GAME_OVER.
Postcondiciones	La puntuación o la energía quedan actualizadas.
Reglas de Negocio	Los premios y obstáculos solo aplican su efecto una vez.
________________________________________
--8. Bitácora de uso de IA

Herramienta utilizada
Se ha utilizado una IA integrada en Visual Studio Code y ChatGPT como apoyo para diseñar, generar y corregir el proyecto.

Rol asignado a la IA
La IA ha actuado como asistente de programación, ayudando a crear la estructura de clases, corregir errores y mejorar la documentación.

Prompts utilizados
Prompt 1:
Genera un pormpt para Copilot en vs para generar un videojuego 2D por consola. La temática será F1 Alonso: Carrera de Supervivencia 2D. Limítate a no generar mas de 6 clases. Fernando Alonso será el jugador principal y consistirá en esquivar obstáculos y recoger trofeos.

Prompt 2:
Genérame un prompt para Copilot en VS que arregle los fallos sin generar clases adicionales y con pequeños comentarios que vayan explicando de qué se encarga cada parte del código.

Error detectado y corrección
La IA generó inicialmente una versión con un bucle infinito parecido al de un videojuego real. Esto no era adecuado porque el enunciado pedía una simulación textual por consola.
Se corrigió eliminando el bucle infinito y usando una simulación paso a paso desde Main.

Reflexión crítica
La IA ha sido útil para avanzar más rápido y organizar el código, pero sus respuestas deben revisarse. Puede crear clases innecesarias, código demasiado avanzado o soluciones que no cumplen exactamente el enunciado. Por eso se revisó el proyecto y se adaptó a los requisitos del profesor.
________________________________________
--9. Ejecución del proyecto

Requisitos
•	Java JDK 8 o superior.
•	Maven.
•	Visual Studio Code o cualquier IDE compatible con Java.
Ejecutar desde Visual Studio Code
1.	Abrir la carpeta completa del proyecto.
2.	Abrir Main.java.
3.	Pulsar Run sobre el método main.
Ejecutar desde terminal
Compilar:
mvn clean compile
Ejecutar:
mvn exec:java -Dexec.mainClass="com.f1alonso.Main"
________________________________________
--10. Estructura del proyecto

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
