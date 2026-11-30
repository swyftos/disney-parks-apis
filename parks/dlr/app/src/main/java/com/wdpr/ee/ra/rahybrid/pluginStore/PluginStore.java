package com.wdpr.ee.ra.rahybrid.pluginStore;

import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface PluginStore {
    Plugin getPlugin(String str);

    Collection<Plugin> getPlugins();
}
