package kniumm.libsalad.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kniumm.libsalad.client.ChestRenderProvider;
import kniumm.libsalad.client.ChestRenderers;
import kniumm.libsalad.client.ChestRenderStateExtension;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChestRenderer.class)
public class ChestRendererMixin {
    @Inject(
            method = "extractRenderState*",
            at = @At("TAIL")
    )
    private void metachest$setSprite(
            BlockEntity blockEntity,
            ChestRenderState state,
            float partialTicks,
            Vec3 cameraPosition,
            ModelFeatureRenderer.CrumblingOverlay breakProgress,
            CallbackInfo ci
    ) {
        ChestRenderProvider renderProvider = ChestRenderers.get(blockEntity.getType());

        if (renderProvider != null) {
            ((ChestRenderStateExtension) state).metachest$setCustomSprite(
                    renderProvider.getSprite()
            );
        }
    }

    @ModifyExpressionValue(
            method = "submit*",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/Sheets;chooseSprite(Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState$ChestMaterialType;Lnet/minecraft/world/level/block/state/properties/ChestType;)Lnet/minecraft/client/resources/model/sprite/SpriteId;"
            )
    )
    private SpriteId metachest$replaceSprite(
            SpriteId original,
            ChestRenderState state
    ) {
        SpriteId custom =
                ((ChestRenderStateExtension) state).metachest$getCustomSprite();

        return custom != null ? custom : original;
    }
}