package com.wdpr.ee.ra.rahybrid.plugin.camera;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class CameraPermissionPlugin extends Plugin {
    public static final String ID = "CameraPermissionPlugin";
    private CameraPermissionPluginListener cameraPermissionPluginListener;

    public CameraPermissionPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
    }

    public CameraPermissionPluginListener getCameraPermissionPluginListener() {
        return this.cameraPermissionPluginListener;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return ID;
    }

    public void setCameraPermissionPluginListener(CameraPermissionPluginListener cameraPermissionPluginListener) {
        this.cameraPermissionPluginListener = cameraPermissionPluginListener;
    }
}
