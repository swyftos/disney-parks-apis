package com.wdpr.ee.ra.rahybrid.plugin.camera;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public class CameraPermissionPlugin extends Plugin {
    public CameraPermissionPluginListener getCameraPermissionPluginListener() {
        return null;
    }

    public CameraPermissionPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "CameraPermissionPlugin";
    }
}
