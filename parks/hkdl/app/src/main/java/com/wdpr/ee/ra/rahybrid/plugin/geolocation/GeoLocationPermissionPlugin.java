package com.wdpr.ee.ra.rahybrid.plugin.geolocation;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class GeoLocationPermissionPlugin extends Plugin {
    public static final String ID = "GeoLocationPermissionPlugin";
    private GeoLocationPermissionPluginListener geoLocationPermissionPluginListener;

    public GeoLocationPermissionPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    public GeoLocationPermissionPluginListener getGeoLocationPermissionPluginListener() {
        return this.geoLocationPermissionPluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return ID;
    }

    public void setGeoLocationPermissionPluginListener(GeoLocationPermissionPluginListener geoLocationPermissionPluginListener) {
        this.geoLocationPermissionPluginListener = geoLocationPermissionPluginListener;
    }
}
