# Tier Shields (Escudos por Tiers)

Cuatro escudos para Minecraft 26.3 (Fabric), con tus modelos 3D de Blockbench y compatibles con las animaciones de **Actions & Beyond**.

| Escudo | Durabilidad | Relación | Se repara con | Centro de la receta |
|---|---|---|---|---|
| Piedra | 112 | 1/3 de hierro (menor que cobre) | piedra/cobblestone | cobblestone (material de piedra) |
| Cobre | 168 | 1/2 de hierro | lingote de cobre | lingote de cobre |
| *(Hierro = escudo vanilla)* | 336 | referencia | — | — |
| Diamante | 504 | hierro + ½ hierro | diamante | diamante |
| Netherita | 1008 | 2× diamante | lingote de netherita | lingote de netherita |

> Supuesto: como "escudo de hierro" no existe en vanilla, tomé el escudo normal (336, se fabrica con un lingote de hierro) como referencia.
> Si tu referencia es otra, cambia `IRON_REFERENCE` en `TierShields.java` y todo se recalcula solo.

## Receta (igual que el escudo vanilla)
```
T M T
T T T
_ T _
```
T = cualquier tablón, M = el material del escudo (en vanilla es el lingote de hierro).

## Cómo funciona la compatibilidad con Actions & Beyond
Las animaciones del jugador de A&B se activan con el tag de ítems **`oreville:is_shield`** (o con el id `minecraft:shield`).
Este mod mete sus 4 escudos en ese tag (`data/oreville/tags/item/is_shield.json`), así que A&B los trata como escudos
sin que A&B tenga que saber que existen. A&B es *recomendado*, no obligatorio.

## Compilar
1. Entra a https://fabricmc.net/develop, elige **26.3**, y genera un template.
2. Copia a este proyecto los valores de `loom_version` y `fabric_api_version` (y el id del plugin si difiere) en `gradle.properties` / `build.gradle`.
3. `./gradlew build` (Java 25) -> `build/libs/tiershields-1.0.0.jar`.
4. Jar + Fabric API + Actions & Beyond (+ GeckoLib) en `mods/`.

## Ajustes finos que probablemente querrás hacer
- **Icono de inventario / suelo / marco**: añadí `display.gui|ground|fixed` calculados para centrar tu modelo (que está modelado "de costado" para la mano).
  Si el icono sale de espaldas, cambia el `90` de `rotation` por `-90` en `models/item/*.json`. Si queda descentrado, ajusta `translation`.
- Los modelos conservan tus `display.thirdperson_lefthand`.

## Compilar en GitHub (sin instalar nada)
1. Crea un repo nuevo y sube TODO el contenido de esta carpeta (incluida `.github/`).
2. `gradle.properties` ya trae loom `1.18-SNAPSHOT` y Fabric API `0.169.0+26.3` (verificados en diciembre 2026).
3. Pestaña **Actions** -> workflow **build** -> **Run workflow** (o se lanza solo al hacer push).
4. Al terminar (verde), entra a la ejecución -> **Artifacts** -> `tiershields-jar`. Dentro está el `.jar` (usa el que no termina en `-sources`).
