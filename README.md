# Evil Beetroot (UNOFFICIAL)

Fabric 1.21.1 port of [Evil Beetroot 0.14.4 by wdfeer](https://github.com/wdfeer/evil-beetroot/tree/dcd961a1a29b81b48981e3d7cb5ab7b8eab4d295). Distributed under GPL-3.0-only. Original models, textures and gameplay by wdfeer. Unofficial adaptation by JustHari01, 2026-12-30.

Install on both client and server with Java 21, Fabric Loader 0.16.14 or newer, Fabric API and Fabric Language Kotlin 1.13.5+kotlin.2.2.10 or newer. Use Gradle 8.14.3 with JDK 21 and run gradle build.

Changes include 1.21.1 recipes, armor registration, component-based tools, attribute IDs, melee reach and packed renderer colors. Pending boss spawns now resolve the current player by UUID after the delay and cancel at server shutdown. Players who disconnect before the timer expires must be back online at expiry for the boss to spawn. Back up existing worlds. Migration of previously consumed heart bonuses has not been tested.

Dedicated server checks included summoning the three mobs, unlocking twelve recipes, equipment attributes and a delayed boss spawn after twenty player-attributed kills. All 21 PNG assets match upstream. Client rendering and natural spawn rates have not been tested.

AI tools assisted with porting, testing and documentation.
