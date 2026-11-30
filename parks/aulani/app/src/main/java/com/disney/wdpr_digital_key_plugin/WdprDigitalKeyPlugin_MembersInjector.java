package com.disney.wdpr_digital_key_plugin;

import com.disney.wdpr_digital_key_plugin.controller.DigitalKeyPluginController;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class WdprDigitalKeyPlugin_MembersInjector implements MembersInjector<WdprDigitalKeyPlugin> {
    private final Provider<DigitalKeyPluginController> controllerProvider;

    public WdprDigitalKeyPlugin_MembersInjector(Provider<DigitalKeyPluginController> provider) {
        this.controllerProvider = provider;
    }

    public static MembersInjector<WdprDigitalKeyPlugin> create(Provider<DigitalKeyPluginController> provider) {
        return new WdprDigitalKeyPlugin_MembersInjector(provider);
    }

    public void injectMembers(WdprDigitalKeyPlugin wdprDigitalKeyPlugin) {
        injectController(wdprDigitalKeyPlugin, (DigitalKeyPluginController) this.controllerProvider.get());
    }

    public static void injectController(WdprDigitalKeyPlugin wdprDigitalKeyPlugin, DigitalKeyPluginController digitalKeyPluginController) {
        wdprDigitalKeyPlugin.controller = digitalKeyPluginController;
    }
}
