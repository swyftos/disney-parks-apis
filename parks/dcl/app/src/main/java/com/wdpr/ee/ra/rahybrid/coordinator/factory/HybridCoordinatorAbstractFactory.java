package com.wdpr.ee.ra.rahybrid.coordinator.factory;

import android.content.Context;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public class HybridCoordinatorAbstractFactory {
    public static HybridCoordinatorFactory factory(Context context, HybridWebConfig hybridWebConfig) {
        if (hybridWebConfig.getBundle() == null) {
            return new HybridRemoteCoordinatorFactory(context);
        }
        return new HybridEmbeddedCoordinatorFactory(context, new HybridContentServer(context, hybridWebConfig));
    }
}
