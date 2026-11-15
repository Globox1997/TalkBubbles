package net.talkbubbles.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.talkbubbles.TalkBubbles;

@Environment(EnvType.CLIENT)
public class TalkBubblesFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        TalkBubbles.init();
    }

}
