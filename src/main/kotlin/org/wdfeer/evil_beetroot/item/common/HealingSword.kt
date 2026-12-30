package org.wdfeer.evil_beetroot.item.common

import net.minecraft.item.tooltip.TooltipType
import net.minecraft.entity.Entity
import net.minecraft.entity.LivingEntity
import net.minecraft.item.*
import net.minecraft.registry.RegistryKey
import net.minecraft.text.Text
import net.minecraft.util.Formatting
import net.minecraft.world.World
import org.wdfeer.evil_beetroot.config.BeetConfig

abstract class HealingSword(damage: Int, speed: Float) : SwordItem(ToolMaterials.DIAMOND, net.minecraft.item.Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.DIAMOND, damage, speed - 4f))), Groupable {
    override fun getItemGroup(): RegistryKey<ItemGroup> = ItemGroups.COMBAT

    override fun postHit(stack: ItemStack?, target: LivingEntity?, attacker: LivingEntity?): Boolean {
        if (target != null && attacker != null) {
            attacker.heal(BeetConfig.SWORDS_HEAL)
        }

        return super.postHit(stack, target, attacker)
    }

    override fun appendTooltip(
        stack: ItemStack?,
        world: net.minecraft.item.Item.TooltipContext?,
        tooltip: MutableList<Text>?,
        context: TooltipType?
    ) {
        RepairingTool.appendTooltip(tooltip)
        tooltip?.add(Text.translatable("tooltip.evil_beetroot.heal_on_hit").formatted(Formatting.DARK_RED))
        super.appendTooltip(stack, world, tooltip, context)
    }

    override fun inventoryTick(stack: ItemStack?, world: World?, entity: Entity?, slot: Int, selected: Boolean) {
        RepairingTool.inventoryTick(stack, world, entity)
        super.inventoryTick(stack, world, entity, slot, selected)
    }
}