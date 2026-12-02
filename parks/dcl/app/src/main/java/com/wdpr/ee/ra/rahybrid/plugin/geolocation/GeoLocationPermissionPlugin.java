package com.wdpr.ee.ra.rahybrid.plugin.geolocation;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public class GeoLocationPermissionPlugin extends Plugin {
    public GeoLocationPermissionPluginListener getGeoLocationPermissionPluginListener() {
        return null;
    }

    public GeoLocationPermissionPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "GeoLocationPermissionPlugin";
    }
}
