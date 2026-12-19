package com.skebob.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class SkebobEntity extends TameableEntity {
    public SkebobEntity(EntityType<? extends TameableEntity> entityType, World world) {
        super(entityType, world);
        this.setTamed(false);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new SitGoal(this));
        this.goalSelector.add(3, new FollowOwnerGoal(this, 1.15D, 4.0F, 2.0F, false));
        this.goalSelector.add(4, new TemptGoal(this, 1.0D, Ingredient.ofItems(Items.PUMPKIN, Items.PUMPKIN_SEEDS, Items.BREAD), false));
        this.goalSelector.add(5, new FollowNearestPlayerGoal(this, 1.05D, 3.0F, 16.0F));
        this.goalSelector.add(6, new WanderAroundFarGoal(this, 0.8D));
        this.goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
    }

    public static DefaultAttributeContainer.Builder createSkebobAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.30D);
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack stack = player.getStackInHand(hand);

        if (this.getWorld().isClient) {
            boolean canInteract = this.isOwner(player) || this.isTamed() || (!this.isTamed() && (stack.isOf(Items.PUMPKIN) || stack.isOf(Items.PUMPKIN_SEEDS) || stack.isEmpty()));
            return canInteract ? ActionResult.CONSUME : ActionResult.PASS;
        }

        if (this.isTamed()) {
            if (this.isOwner(player)) {
                this.setSitting(!this.isSitting());
                this.jumping = false;
                this.navigation.stop();
                return ActionResult.SUCCESS;
            }
        } else {
            if (stack.isOf(Items.PUMPKIN) || stack.isOf(Items.PUMPKIN_SEEDS)) {
                if (!player.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
            }
            this.setOwner(player);
            this.navigation.stop();
            this.setSitting(false);
            this.getWorld().sendEntityStatus(this, (byte) 7);
            this.playSound(SoundEvents.ENTITY_PARROT_AMBIENT, 1.0f, 0.8f);
            return ActionResult.SUCCESS;
        }

        return super.interactMob(player, hand);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    @Override
    public EntityView method_48926() {
        return this.getWorld();
    }

    static class FollowNearestPlayerGoal extends Goal {
        private final SkebobEntity mob;
        private PlayerEntity targetPlayer;
        private final double speed;
        private final float minDist;
        private final float maxDist;

        public FollowNearestPlayerGoal(SkebobEntity mob, double speed, float minDist, float maxDist) {
            this.mob = mob;
            this.speed = speed;
            this.minDist = minDist;
            this.maxDist = maxDist;
        }

        @Override
        public boolean canStart() {
            if (this.mob.isTamed() || this.mob.isSitting()) return false;
            this.targetPlayer = this.mob.getWorld().getClosestPlayer(this.mob, this.maxDist);
            return this.targetPlayer != null && this.mob.squaredDistanceTo(this.targetPlayer) > (double)(this.minDist * this.minDist);
        }

        @Override
        public boolean shouldContinue() {
            return !this.mob.isTamed() && !this.mob.isSitting()
                    && this.targetPlayer != null && this.targetPlayer.isAlive()
                    && this.mob.squaredDistanceTo(this.targetPlayer) > (double)(this.minDist * this.minDist)
                    && this.mob.squaredDistanceTo(this.targetPlayer) < (double)(this.maxDist * this.maxDist);
        }

        @Override
        public void tick() {
            if (this.targetPlayer != null) {
                this.mob.getLookControl().lookAt(this.targetPlayer, 10.0F, (float)this.mob.getMaxLookPitchChange());
                this.mob.getNavigation().startMovingTo(this.targetPlayer, this.speed);
            }
        }
    }
}
