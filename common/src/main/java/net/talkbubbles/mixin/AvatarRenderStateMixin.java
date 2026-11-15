package net.talkbubbles.mixin;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(AvatarRenderState.class)
public class AvatarRenderStateMixin {

    @Unique
    private @Nullable List<String> talkBubbles$chatText = null;

    @Unique
    private int talkBubbles$width = 0;

    @Unique
    private int talkBubbles$height = 0;

}
