# SoloFarm

Juego 2D de cazadores inspirado en *Solo Leveling*, hecho en Java con JavaFX y Maven.

Sigue la progresion del manhwa: un cazador de rango E, el mas debil del mundo,
recibe el Sistema, sube de nivel, despeja puertas, extrae sombras para formar
su ejercito y avanza de rango E hasta S.

## Mecanicas

- **Rangos E a S**: el rango del cazador depende de su nivel. Las puertas
  nunca superan tu rango.
- **Puertas**: 3 a 5 enemigos y un jefe al final. Se pueden buscar nuevas puertas.
- **Combate por turnos**: atacar, Golpe de Sombra (usa MP) o huir.
- **Extraccion de sombras**: cuando un enemigo baja al 15% de HP puedes
  extraerlo y se une a tu ejercito. Las sombras atacan en cada turno.
- **Atributos**: Fuerza, Agilidad, Inteligencia y Vitalidad. Cada nivel da 3 puntos.
- **Historia**: capitulos que se desbloquean al subir de nivel.
- **Guardado**: la partida se guarda en `~/.solofarm/partida.properties`.

## Requisitos

- JDK 17 o superior
- Maven 3.8 o superior (JavaFX se descarga desde Maven Central)

## Ejecutar

```bash
mvn javafx:run
```

## Estructura

```
src/main/java/com/solofarm/
  Main.java              Navegacion entre pantallas
  modelo/                Cazador, Enemigo, Sombra, Puerta, Rango, Atributos
  logica/                Batalla, FabricaPuertas, Historia, EstadoJuego, Guardado
  ui/                    PantallaMenu, PantallaCentro, PantallaBatalla, Ui
src/main/resources/
  estilo.css             Tema oscuro
```
