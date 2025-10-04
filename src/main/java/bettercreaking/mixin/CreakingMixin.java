package bettercreaking.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.CreakingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreakingEntity.class)
public abstract class CreakingMixin extends HostileEntity {
    protected CreakingMixin(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "tryAttack", at = @At("HEAD"))
    private void onAttack(ServerWorld world, Entity target, CallbackInfoReturnable<Boolean> cir) {
        EntityAttributeInstance attribute = getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
        attribute.setBaseValue(attribute.getBaseValue() + 1);
    }

    @Inject(method = "becomeAngryAndGetPlayer", at = @At("HEAD"))
    private void onAttacked(DamageSource damageSource, CallbackInfoReturnable<PlayerEntity> cir) {
        EntityAttributeInstance attribute = getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
        if(attribute.getBaseValue() < 18) attribute.setBaseValue(attribute.getBaseValue() + 1);
        getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).setBaseValue(0.55);
    }
}
