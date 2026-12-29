package com.example.focusmode;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public final class FocusModeClient implements ClientModInitializer {
    public static boolean ENABLED = false;

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(literal("focusmode").executes(context -> {
                ENABLED = !ENABLED;
                context.getSource().sendFeedback(Component.literal(
                    ENABLED ? "FocusMode: ON" : "FocusMode: OFF"
                ));
                return 1;
            }))
        );
    }
}
