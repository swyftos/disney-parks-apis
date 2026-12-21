package com.wdpr.ee.ra.rahybrid.coordinator.factory;

import android.content.Context;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HybridCoordinatorAbstractFactory {
    public static HybridCoordinatorFactory factory(Context context, HybridWebConfig hybridWebConfig) {
        if (hybridWebConfig.getBundle() == null) {
            return new HybridRemoteCoordinatorFactory(context);
        }
        return new HybridEmbeddedCoordinatorFactory(context, new HybridContentServer(context, hybridWebConfig));
    }
}
