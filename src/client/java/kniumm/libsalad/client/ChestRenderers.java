package kniumm.libsalad.client;

import kniumm.libsalad.Libsalad;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;

public class ChestRenderers {
    private static final HashMap<BlockEntityType<?>, ChestRenderProvider> PROVIDERS = HashMap.newHashMap(64);

    public static <T extends BlockEntity & LidBlockEntity> void register(final BlockEntityType<? extends @NonNull T> blockEntityType, @NonNull ChestRenderProvider provider) {
        Libsalad.LOGGER.info("Registering new provider in ChestRenderers: blockEntityType={}, sprite={}", blockEntityType, provider.getSprite());

        PROVIDERS.put(blockEntityType, provider);

        BlockEntityRenderers.register(
                blockEntityType,
                ChestRenderer::new
        );
    }

    public static ChestRenderProvider get(BlockEntityType<?> blockEntityType) {
        return PROVIDERS.get(blockEntityType);
    }

    public static void initialize() {}
}
