package com.example;

import com.example.command.impl.ExampleCommand;
import com.example.manager.impl.ExampleRegisteredClass;
import com.example.module.impl.Example;
import com.ricedotwho.rsm.addon.Addon;
import com.ricedotwho.rsm.addon.AddonLoader;
import com.ricedotwho.rsm.addon.InitAddon;
import com.ricedotwho.rsm.command.Command;
import com.ricedotwho.rsm.utils.ChatUtils;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class ExampleAddon implements InitAddon {
    @Getter
    private static final Logger logger = LogManager.getLogger("exampleaddon");

    @Override
    public void onInitialize() {
        ChatUtils.chat("Example addon loaded!");
    }

    @Override
    public void onUnload() {
        ChatUtils.chat("Example addon unloaded!");
    }

    @Override
    public List<Class<?>> getModules() {
        return List.of(Example.class);
    }

    @Override
    public List<Class<?>> getRegisteredClasses() {
        return List.of(ExampleRegisteredClass.class);
    }

    @Override
    public List<Class<? extends Command>> getCommands() {
        return List.of(ExampleCommand.class);
    }

    @Override
    public void onInitializeClient() {
        AddonLoader.mixinAddon(this);
    }
}