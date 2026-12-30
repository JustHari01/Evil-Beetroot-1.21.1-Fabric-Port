package org.wdfeer.evil_beetroot.material

import net.minecraft.item.*
import net.minecraft.registry.*
import net.minecraft.util.Identifier

object BeetrootArmorMaterial {
    private val diamond = ArmorMaterials.DIAMOND.value()
    val INSTANCE = Registry.registerReference(Registries.ARMOR_MATERIAL, Identifier.of("evil_beetroot","beetroot"),
        ArmorMaterial(diamond.defense(), diamond.enchantability(), diamond.equipSound(),
            diamond.repairIngredient(), listOf(ArmorMaterial.Layer(Identifier.ofVanilla("beetroot"))),
            diamond.toughness(), diamond.knockbackResistance()))
}
