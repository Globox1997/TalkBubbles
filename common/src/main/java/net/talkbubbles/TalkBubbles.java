package net.talkbubbles;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.talkbubbles.config.TalkBubblesConfig;

public class TalkBubbles {

    public static final String MOD_ID = "talkbubbles";

    public static TalkBubblesConfig CONFIG = new TalkBubblesConfig();

    public static void init() {
        AutoConfig.register(TalkBubblesConfig.class, JanksonConfigSerializer::new);
        CONFIG = AutoConfig.getConfigHolder(TalkBubblesConfig.class).getConfig();
    }

}
