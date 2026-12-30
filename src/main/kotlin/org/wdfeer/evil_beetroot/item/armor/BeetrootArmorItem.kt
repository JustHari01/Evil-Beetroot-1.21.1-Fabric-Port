package org.wdfeer.evil_beetroot.item.armor

import net.minecraft.item.tooltip.TooltipType
import net.minecraft.entity.Entity
import net.minecraft.item.*
import net.minecraft.registry.RegistryKey
import net.minecraft.text.Text
import net.minecraft.world.World
import org.wdfeer.evil_beetroot.item.common.Groupable
import org.wdfeer.evil_beetroot.item.common.Identifiable
import org.wdfeer.evil_beetroot.item.common.RepairingTool
import org.wdfeer.evil_beetroot.material.BeetrootArmorMaterial

class BeetrootArmorItem(
    type: Type,
    private val name: String
) : ArmorItem(BeetrootArmorMaterial.INSTANCE, type, net.minecraft.item.Item.Settings().maxDamage(type.getMaxDamage(33))), Identifiable, Groupable {
    override fun getItemName(): String = name
    override fun getItemGroup(): RegistryKey<ItemGroup> = ItemGroups.COMBAT

    override fun inventoryTick(stack: ItemStack?, world: World?, entity: Entity?, slot: Int, selected: Boolean) {
        RepairingTool.inventoryTick(stack, world, entity)
        super.inventoryTick(stack, world, entity, slot, selected)
    }

    override fun appendTooltip(
        stack: ItemStack?,
        world: net.minecraft.item.Item.TooltipContext?,
        tooltip: MutableList<Text>?,
        context: TooltipType?
    ) {
        RepairingTool.appendTooltip(tooltip)
        super.appendTooltip(stack, world, tooltip, context)
    }
}