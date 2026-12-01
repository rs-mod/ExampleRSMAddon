package com.example.manager.impl;

import com.ricedotwho.rsm.event.api.SubscribeEvent;
import com.ricedotwho.rsm.event.impl.game.TickEvent;
import com.ricedotwho.rsm.utils.ChatUtils;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ExampleRegisteredClass {

    @SubscribeEvent
    public void onSecond(TickEvent.ClientStart event) {
        if (event.getTime() % 20 != 0) return;
        ChatUtils.chat("On Second!");
    }
}
