package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.network.ConnectivityMonitor;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideConnectivityMonitorFactory implements e<ConnectivityMonitor> {
    private final j<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideConnectivityMonitorFactory(DIModule dIModule, j<Context> jVar) {
        this.module = dIModule;
        this.appContextProvider = jVar;
    }

    public static DIModule_ProvideConnectivityMonitorFactory create(DIModule dIModule, j<Context> jVar) {
        return new DIModule_ProvideConnectivityMonitorFactory(dIModule, jVar);
    }

    public static ConnectivityMonitor provideConnectivityMonitor(DIModule dIModule, Context context) {
        return (ConnectivityMonitor) i.e(dIModule.provideConnectivityMonitor(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConnectivityMonitor m63get() {
        return provideConnectivityMonitor(this.module, (Context) this.appContextProvider.get());
    }
}
