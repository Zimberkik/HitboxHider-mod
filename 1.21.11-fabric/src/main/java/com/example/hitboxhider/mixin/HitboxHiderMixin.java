package com.example.hitboxhider.mixin;

import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class HitboxHiderMixin {

    // В 1.21.11 метод для хитбоксов называется appendHitboxes
    @Inject(method = "appendHitboxes", at = @At("HEAD"), cancellable = true)
    private void onAppendHitboxes(Entity entity, Object builder, float tickProgress, CallbackInfo ci) {
        // Если сущность — картина или рамка, отменяем добавление хитбокса
        if (entity instanceof PaintingEntity || entity instanceof ItemFrameEntity) {
            ci.cancel();
        }
    }
}