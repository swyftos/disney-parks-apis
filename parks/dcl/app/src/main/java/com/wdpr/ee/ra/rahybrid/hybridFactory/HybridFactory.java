package com.wdpr.ee.ra.rahybrid.hybridFactory;

import android.content.Context;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.coordinator.factory.HybridCoordinatorAbstractFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.header.HTTPHeaderPlugin;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStoreFactory;
import java.net.HttpCookie;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public final class HybridFactory {
    public static HybridCoordinator makeCoordinator(Context context, HybridWebConfig hybridWebConfig, List<Class<? extends Plugin>> list, List<HttpCookie> list2) {
        PluginStore pluginStoreMakePluginStore = PluginStoreFactory.makePluginStore(hybridWebConfig.getPlugins(), list);
        if (list2 != null) {
            ((CookiePlugin) pluginStoreMakePluginStore.getPlugin("CookiePlugin")).setCookies(list2);
        }
        return HybridCoordinatorAbstractFactory.factory(context, hybridWebConfig).makeHybridCoordinator(pluginStoreMakePluginStore, hybridWebConfig);
    }

    public static HybridCoordinator makeCoordinator(Context context, HybridWebConfig hybridWebConfig, List<Class<? extends Plugin>> list, List<HttpCookie> list2, Map<String, String> map) {
        PluginStore pluginStoreMakePluginStore = PluginStoreFactory.makePluginStore(hybridWebConfig.getPlugins(), list);
        if (list2 != null) {
            ((CookiePlugin) pluginStoreMakePluginStore.getPlugin("CookiePlugin")).setCookies(list2);
        }
        if (map != null) {
            ((HTTPHeaderPlugin) pluginStoreMakePluginStore.getPlugin("HTTPHeaderPlugin")).setHTTPHeaders(map);
        }
        return HybridCoordinatorAbstractFactory.factory(context, hybridWebConfig).makeHybridCoordinator(pluginStoreMakePluginStore, hybridWebConfig);
    }
}
