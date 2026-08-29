package kniumm.libsalad.client;

import net.fabricmc.api.ClientModInitializer;

public class LibsaladClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ChestRenderers.initialize();
	}
}