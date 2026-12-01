package com.example.module.impl;

import com.mojang.blaze3d.platform.InputConstants;
import com.ricedotwho.rsm.module.api.Category;
import com.ricedotwho.rsm.module.api.Module;
import com.ricedotwho.rsm.module.api.ModuleInfo;
import com.ricedotwho.rsm.module.api.settings.group.DefaultGroupSetting;
import com.ricedotwho.rsm.module.api.settings.impl.*;
import com.ricedotwho.rsm.type.Color;
import com.ricedotwho.rsm.type.Keybind;
import com.ricedotwho.rsm.utils.ChatUtils;
import lombok.Getter;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2f;

import java.util.Arrays;

@Getter
@ModuleInfo(aliases = "ExampleModule", id = "example-module", category = Category.RENDER, hasKeybind = true, defaultKey = InputConstants.KEY_BACKSPACE)
public class Example extends Module {
    private final BooleanSetting booleanSetting = new BooleanSetting("Boolean", true);
    private final ButtonSetting buttonSetting = new ButtonSetting("Button", "A Button", () -> {
        ChatUtils.chat("woah that button did something");
    });
    private final ColorSetting colourSetting = new ColorSetting("Colour", Color.WHITE);
    private final KeybindSetting keybindSetting = new KeybindSetting("Keybind", new Keybind(InputConstants.KEY_6, false, () -> {
        ChatUtils.chat("woah that keybind did something");
        return false;
    }));
    private final ModeSetting modeSetting = new ModeSetting("Mode", "Item 1", Arrays.asList("Item 1", "Item 2", "Item 3"));
    private final MultiBoolSetting multiBoolSetting = new MultiBoolSetting("MultiBool", Arrays.asList("Option 1", "Option 2", "Option 3"), Arrays.asList("Option 1", "Option 3"));
    private final NumberSetting<Integer> numberSetting = new NumberSetting<>("Number", 0, 100, 67, 1);
    private final StringSetting stringSetting = new StringSetting("String", "A String Setting");

    private final DefaultGroupSetting groupSetting = new DefaultGroupSetting("Group 2", this);
    private final BooleanSetting booleanSetting2 = new BooleanSetting("Boolean 2", false);

    private final HudSetting dragSetting = new HudSetting("A Gui Element", new Vector2f(10, 10)) {
        @Override protected @NotNull Vector2f render(GuiGraphicsExtractor gfx, boolean example) {
            if (example) return dims(text(gfx, "example!", 0, 0, Color.WHITE));
            return dims(text(gfx, "hello", 0, 0, Color.WHITE));
        }
    };

    public Example() {
        groupSetting.add(booleanSetting2);
    }

    @Override
    public void onEnable() {
        ChatUtils.chat(ChatFormatting.GREEN + "Example module enabled!");
        this.keybindSetting.getValue().register();
    }

    @Override
    public void onDisable() {
        ChatUtils.chat(ChatFormatting.RED + "Example module disabled!");
        this.keybindSetting.getValue().unregister();
    }

    @Override
    public void reset() {
        // Reset something on module disable
    }
}
