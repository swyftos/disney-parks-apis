package com.wdpr.ee.ra.rahybrid.coordinator.factory;

import android.content.Context;
import android.text.TextUtils;
import com.wdpr.ee.ra.rahybrid.WebServer;
import com.wdpr.ee.ra.rahybrid.contentbundle.factory.ContentBundleFactory;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.Bundle;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridEmbeddedInteractor;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class HybridEmbeddedCoordinatorFactory implements HybridCoordinatorFactory {
    private static final String TAG = "HybridEmbeddedCoordinatorFactory";
    private ContentBundleFactory contentBundleFactory;
    private Context context;
    private WebServer webServer;

    HybridEmbeddedCoordinatorFactory(Context context, WebServer webServer) {
        this.contentBundleFactory = ContentBundleFactory.getInstance(context);
        this.webServer = webServer;
        this.context = context;
    }

    @Override // com.wdpr.ee.ra.rahybrid.coordinator.factory.HybridCoordinatorFactory
    public HybridCoordinator makeHybridCoordinator(PluginStore pluginStore, HybridWebConfig hybridWebConfig) {
        String id = hybridWebConfig.getId();
        Bundle bundle = hybridWebConfig.getBundle();
        if (bundle == null) {
            RAHybridLog.e(TAG, "No bundle config found for configID: " + id);
            return null;
        }
        try {
            if (TextUtils.isEmpty(this.contentBundleFactory.getContentBundle(id, bundle.getWebContentSyncConfig().getLocalManifestName(), bundle).getActiveVersionPath())) {
                RAHybridLog.e(TAG, "Active version path not set for configID: " + id);
                return null;
            }
            HybridFragment hybridFragment = new HybridFragment();
            hybridFragment.setInteractor(new HybridEmbeddedInteractor(hybridFragment, pluginStore, this.webServer));
            hybridFragment.setWebServer(this.webServer);
            ((PrintPlugin) pluginStore.getPlugin("PrintPlugin")).setPrintContext(this.context);
            return new HybridCoordinator(hybridFragment, pluginStore, hybridWebConfig);
        } catch (Exception e) {
            e.printStackTrace();
            RAHybridLog.e(TAG, "contentBundleFactory.getContentBundle() Exception : " + e.getMessage(), e);
            return null;
        }
    }
}
