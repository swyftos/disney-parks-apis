package com.wdpr.ee.ra.rahybrid.plugin;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Plugin {
    private PluginConfig config;

    public abstract String getId();

    public Plugin(PluginConfig pluginConfig) {
        this.config = pluginConfig;
    }
}
