package com.example.physicsmod;

import com.example.physicsmod.entity.DebrisEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.List;

public class BlockBreakHandler {

    @SubscribeEvent
    public void onBlockBreak(BlockEvent.BreakEvent event) {
        LevelAccessor accessor = event.getLevel();
        if (!(accessor instanceof ServerLevel level)) return;

        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) return;

        event.setCanceled(true);

        List<ItemStack> drops = Block.getDrops(
                state, level, pos, level.getBlockEntity(pos),
                event.getPlayer(), event.getPlayer().getMainHandItem()
        );

        level.removeBlock(pos, false);

        for (ItemStack drop : drops) {
            Block.popResource(level, pos, drop);
        }

        RandomSource random = level.random;
        int count = 6 + random.nextInt(5);
        for (int i = 0; i < count; i++) {
            double x = pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.7;
            double y = pos.getY() + 0.5 + (random.nextDouble() - 0.5) * 0.7;
            double z = pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.7;

            DebrisEntity debris = new DebrisEntity(level, x, y, z, state);
            debris.setDeltaMovement(
                    (random.nextDouble() - 0.5) * 0.25,
                    random.nextDouble() * 0.25 + 0.05,
                    (random.nextDouble() - 0.5) * 0.25
            );
            level.addFreshEntity(debris);
        }
    }
}
