package com.legxshi.notelemetry;

import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;

@AddonMain
public class NoTelemetry extends LabyAddon<NoTelemetryConfiguration> {

    @Override
    protected void enable() {
        this.registerSettingCategory();
    }

    @Override
    protected Class<NoTelemetryConfiguration> configurationClass() {
        return NoTelemetryConfiguration.class;
    }
}
