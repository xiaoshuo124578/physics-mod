package com.example.physicsmod.entity;

import com.example.physicsmod.ModEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class DebrisEntity extends Entity {

    private static final EntityDataAccessor<BlockState> DATA_STATE =
            SynchedEntityData.defineId(DebrisEntity.class, EntityDataSerializers.BLOCK_STATE);

    private int life = 120;

    public DebrisEntity(EntityType<?> type, Level level) {
        super(type, level);
        this.noPhysics = false;
    }

    public DebrisEntity(Level level, double x, double y, double z, BlockState state) {
        super(ModEntities.DEBRIS.get(), level);
        this.setPos(x, y, z);
        this.setBlockState(state);
        this.setDeltaMovement(
                (level.random.nextDouble() - 0.5) * 0.2,
                level.random.nextDouble() * 0.2,
                (level.random.nextDouble() - 0.5) * 0.2
        );
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_STATE, Blocks.STONE.defaultBlockState());
    }

    public BlockState getBlockState() {
        return this.entityData.get(DATA_STATE);
    }

    public void setBlockState(BlockState state) {
        this.entityData.set(DATA_STATE, state);
    }

    @Override
    public void tick() {
        super.tick();

        Vec3 motion = this.getDeltaMovement();
        this.setDeltaMovement(motion.add(0, -0.045, 0));

        this.move(MoverType.SELF, this.getDeltaMovement());

        if (this.onGround()) {
            Vec3 m = this.getDeltaMovement();
            double bounceY = Math.abs(m.y) > 0.05 ? -m.y * 0.3 : 0;
            this.setDeltaMovement(m.x * 0.65, bounceY, m.z * 0.65);
        }

        if (--this.life <= 0) {
            this.discard();
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Life", this.life);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.life = tag.getInt("Life");
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }
}
