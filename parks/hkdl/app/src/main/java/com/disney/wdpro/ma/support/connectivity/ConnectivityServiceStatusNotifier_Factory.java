package com.disney.wdpro.ma.support.connectivity;

import android.net.ConnectivityManager;
import androidx.lifecycle.u;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class ConnectivityServiceStatusNotifier_Factory implements e<ConnectivityServiceStatusNotifier> {
    private final j<ConnectivityManager> connectivityManagerProvider;
    private final j<u> lifecycleProvider;

    private ConnectivityServiceStatusNotifier_Factory(j<ConnectivityManager> jVar, j<u> jVar2) {
        this.connectivityManagerProvider = jVar;
        this.lifecycleProvider = jVar2;
    }

    public static ConnectivityServiceStatusNotifier_Factory create(j<ConnectivityManager> jVar, j<u> jVar2) {
        return new ConnectivityServiceStatusNotifier_Factory(jVar, jVar2);
    }

    public static ConnectivityServiceStatusNotifier newInstance(ConnectivityManager connectivityManager, u uVar) {
        return new ConnectivityServiceStatusNotifier(connectivityManager, uVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConnectivityServiceStatusNotifier m7get() {
        return newInstance((ConnectivityManager) this.connectivityManagerProvider.get(), (u) this.lifecycleProvider.get());
    }
}
