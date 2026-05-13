package cammy.lick.client.mixin;

import cammy.lick.client.MixinInterface;
import cammy.lick.client.Sun_lickerClient;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import net.minecraft.client.renderer.SkyRenderer;

@Mixin(SkyRenderer.class)
public class WorldRendererMixin{
	@ModifyConstant(
			method = "renderSun",
			constant = @Constant(floatValue = 30.0f)
	)
	private float changeSunSize(float original) {
		return Sun_lickerClient.sunSize;
	}
}