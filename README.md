# SoloFarm (mod Forge)

Mod de Minecraft para **Forge 1.21.1** inspirado en *Solo Leveling*. Se compila con **Gradle** (ForgeGradle 6).

## Estado

Base inicial: un item del Sistema (`Piedra del Sistema`) y el comando `/sistema`.
Los rangos, las puertas y las sombras están pendientes.

## Compilar y probar

Requisitos: JDK 21 y Gradle (o el wrapper de MDK).

```bash
gradle genEclipseRuns        # o genIntellijRuns / genVsCodeRuns, según tu IDE
gradle runClient             # abre Minecraft con el mod cargado
gradle build                 # genera build/libs/solofarm-1.0.0.jar
```

Comandos dentro del juego:

- `/sistema` muestra el estado del cazador.
- `/sistema saludo <nombre>` saluda con tu nombre.

## Versiones

| Parámetro      | Valor     |
|----------------|-----------|
| Minecraft      | 1.21.1    |
| Forge          | 52.0.14   |
| ForgeGradle    | 6.0.x     |

Están en `gradle.properties`. Antes de compilar, confirma la versión de Forge en
https://files.minecraftforge.net y ajústala si hay una más reciente de la 1.21.1.
