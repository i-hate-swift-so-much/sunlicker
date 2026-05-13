package cammy.lick.client;

import cammy.lick.Sun_licker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.concurrent.atomic.AtomicInteger;

public class Sun_lickerClient implements ClientModInitializer {
	public static float sunSize = 30.0F;
	public static final String MODID = "sun_licker";

	int playTick = 0;
	public static boolean recognized = false;

	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if(client.player != null){
				if(sunSize < 80.0F){
					sunSize+=(1.0F/6000.0F);
				}

				if(sunSize >= 80.0F && playTick == 40){
					if(!recognized){
						client.player.sendSystemMessage(Component.literal("<Sun> mmmmmm so tasty"));
						recognized = true;
					}
					client.getSoundManager().play(SimpleSoundInstance.forUI(Sun_licker.lickSound, 1.0F));
					playTick = 0;
					client.player.setHealth(client.player.getHealth() - 5);
				} else if (sunSize >= 80.0F){
					playTick++;
				}
			}

		});
	}
}