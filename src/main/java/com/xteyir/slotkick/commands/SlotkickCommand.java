package com.xteyir.slotkick.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.client.MinecraftClient;
import net.minecraft.command.CommandSource;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;

public class SlotkickCommand extends Command {
    public SlotkickCommand() {
        super("slotkick", "Sends invalid UpdateSelectedSlot packet to test server validation.");
    }

    @Override
    public void build(LiteralArgumentBuilder<CommandSource> builder) {
        builder.executes(context -> {
            MinecraftClient mc = MinecraftClient.getInstance();

            if (mc.getNetworkHandler() == null) {
                error("Not connected to a server!");
                return SINGLE_SUCCESS;
            }

            UpdateSelectedSlotC2SPacket packet = new UpdateSelectedSlotC2SPacket(99);
            mc.getNetworkHandler().sendPacket(packet);
            info("Sent UpdateSelectedSlot with invalid slot (99)");

            return SINGLE_SUCCESS;
        });
    }
}
