# Terraria Potions

Two drinkable potions for Minecraft 1.21.1 on NeoForge, inspired by Terraria's Teleportation Potion and Wormhole Potion.

| | |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.268 or newer |
| Mod version | 1.0.0 |
| Mod id | `terrariapotions` |

Download the jar from the [releases](https://github.com/Oicanji/terraria-potions/releases) page and put it in the `mods` folder. Both potions are also in the Terraria Potions creative tab. Names are translated in English, Brazilian Portuguese, Spanish, French, and German.

## Teleportation Potion

Drink it to teleport to your respawn point. A valid bed or respawn anchor is used when you have one. Otherwise you go to the world spawn. A respawn anchor charge is not spent. The potion is consumed. It stacks to 64.

Craft one with a diamond in the center and empty glass bottles on every other slot.

![Teleportation Potion crafting](images/teleportation-potion-crafting.jpg)

A novice cleric sells one for 2 emeralds. It can also appear in the same chests that can contain iron or gold ingots, with a low chance, in stacks of 3 to 8.

## Wormhole Potion

Drink it to open a list of other players who are online. Click a name to teleport to that player, including across dimensions. The potion is consumed only when you choose someone. Closing the list, or opening it when nobody else is online, leaves the potion in your inventory. It stacks to 64.

Craft one, shapeless, with an eye of ender and an empty glass bottle.

![Wormhole Potion crafting](images/wormhole-potion-crafting.jpg)

A novice cleric sells one for 5 emeralds. It can appear in the same chests as the Teleportation Potion, with a lower chance, in stacks of 1 or 2.

Only clerics sell these potions.

## Building

Java 21 is required.

```
./gradlew build
```

The jar is written to `build/libs`.

## License

[CC0 1.0 Universal](https://creativecommons.org/publicdomain/zero/1.0/). You can use, copy, reproduce, modify, and improve this mod for any purpose, without asking permission.
