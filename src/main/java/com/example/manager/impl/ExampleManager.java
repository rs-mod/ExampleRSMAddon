package com.example.manager.impl;

import com.ricedotwho.rsm.event.api.SubscribeEvent;
import com.ricedotwho.rsm.event.impl.client.TimeEvent;
import com.ricedotwho.rsm.event.impl.game.TickEvent;
import com.ricedotwho.rsm.utils.ChatUtils;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ExampleManager {

    @SubscribeEvent
    public void onSecond(TickEvent.ClientStart event) {
        if (event.getTime() % 20 != 0) return;
        ChatUtils.chat("On Second!");
    }
}
