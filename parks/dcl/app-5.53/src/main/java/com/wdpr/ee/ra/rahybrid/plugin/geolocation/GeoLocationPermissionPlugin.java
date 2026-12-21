package com.wdpr.ee.ra.rahybrid.plugin.geolocation;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
