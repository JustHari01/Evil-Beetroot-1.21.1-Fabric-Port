package org.wdfeer.evil_beetroot.item.tool

import net.minecraft.block.BlockState
import net.minecraft.item.tooltip.TooltipType
import net.minecraft.entity.Entity
import net.minecraft.entity.LivingEntity
import net.minecraft.item.*
import net.minecraft.registry.RegistryKey
import net.minecraft.text.Text
import net.minecraft.util.math.BlockPos
import net.minecraft.world.World
import org.wdfeer.evil_beetroot.item.common.FeedingTool
import org.wdfeer.evil_beetroot.item.common.Groupable
import org.wdfeer.evil_beetroot.item.common.Identifiable
import org.wdfeer.evil_beetroot.item.common.RepairingTool

class BeetrootPickaxe : PickaxeItem(ToolMaterials.DIAMOND, net.minecraft.item.Item.Settings().attributeModifiers(net.minecraft.item.MiningToolItem.createAttributeModifiers(ToolMaterials.DIAMOND, 1f, 1.2f - 4f))), Identifiable, Groupable {
    override fun getItemGroup(): RegistryKey<ItemGroup> = ItemGroups.TOOLS
    override fun getItemName(): String = "beetroot_pickaxe"

    override fun postMine(
        stack: ItemStack?,
        world: World?,
        state: BlockState?,
        pos: BlockPos?,
        miner: LivingEntity?
    ): Boolean {
        FeedingTool.postMine(miner)

        return super.postMine(stack, world, state, pos, miner)
    }

    override fun appendTooltip(
        stack: ItemStack?,
        world: net.minecraft.item.Item.TooltipContext?,
        tooltip: MutableList<Text>?,
        context: TooltipType?
    ) {
        RepairingTool.appendTooltip(tooltip)
        FeedingTool.appendTooltip(tooltip)

        super.appendTooltip(stack, world, tooltip, context)
    }

    override fun inventoryTick(stack: ItemStack?, world: World?, entity: Entity?, slot: Int, selected: Boolean) {
        RepairingTool.inventoryTick(stack, world, entity)
        super.inventoryTick(stack, world, entity, slot, selected)
    }
}