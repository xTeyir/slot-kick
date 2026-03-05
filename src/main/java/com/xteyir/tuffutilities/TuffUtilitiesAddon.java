package com.xteyir.tuffutilities;

import com.xteyir.tuffutilities.commands.TestPacketCommand;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.GithubRepo;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import org.slf4j.Logger;

public class TuffUtilitiesAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOG.info("Initializing Tuff Utilities Addon");

        Commands.add(new TestPacketCommand());
    }

    @Override
    public void onRegisterCategories() {

    }

    @Override
    public String getPackage() {
        return "com.xteyir.tuffutilities";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("xTeyir", "tuff-utilities");
    }
}
