package com.wdpr.ee.ra.rahybrid.coordinator.factory;

import android.content.Context;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridInteractor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class HybridRemoteCoordinatorFactory implements HybridCoordinatorFactory {
    private Context context;

    HybridRemoteCoordinatorFactory(Context context) {
        this.context = context;
    }

    @Override // com.wdpr.ee.ra.rahybrid.coordinator.factory.HybridCoordinatorFactory
    public HybridCoordinator makeHybridCoordinator(PluginStore pluginStore, HybridWebConfig hybridWebConfig) {
        HybridFragment hybridFragment = new HybridFragment();
        hybridFragment.setInteractor(new HybridInteractor(hybridFragment, pluginStore));
        ((PrintPlugin) pluginStore.getPlugin("PrintPlugin")).setPrintContext(this.context);
        return new HybridCoordinator(hybridFragment, pluginStore, hybridWebConfig);
    }
}
