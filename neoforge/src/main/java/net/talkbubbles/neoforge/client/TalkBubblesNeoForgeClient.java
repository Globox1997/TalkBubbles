package net.talkbubbles.neoforge.client;

import me.shedaniel.autoconfig.AutoConfigClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.talkbubbles.TalkBubbles;
import net.talkbubbles.config.TalkBubblesConfig;

@Mod(value = TalkBubbles.MOD_ID, dist = Dist.CLIENT)
public class TalkBubblesNeoForgeClient {

    public TalkBubblesNeoForgeClient(ModContainer container) {
        TalkBubbles.init();

        container.registerExtensionPoint(IConfigScreenFactory.class,
                (modContainer, parent) -> AutoConfigClient.getConfigScreen(TalkBubblesConfig.class, parent).get());
    }

}
