package com.xteyir.slotkick;

import com.xteyir.slotkick.commands.SlotkickCommand;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import org.slf4j.Logger;

public class SlotKickAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOG.info("Initializing Slot Kick Addon");

        Commands.add(new SlotkickCommand());
    }

    @Override
    public void onRegisterCategories() {

    }

    @Override
    public String getPackage() {
        return "com.xteyir.slotkick";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("xTeyir", "slot-kick");
    }
}
