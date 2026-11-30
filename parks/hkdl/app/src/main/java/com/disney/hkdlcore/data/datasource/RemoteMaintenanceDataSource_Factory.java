package com.disney.hkdlcore.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteMaintenanceDataSource_Factory implements e<RemoteMaintenanceDataSource> {
    private final j<n> crashHelperProvider;
    private final j<NetworkManager> networkManagerProvider;

    private RemoteMaintenanceDataSource_Factory(j<NetworkManager> jVar, j<n> jVar2) {
        this.networkManagerProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static RemoteMaintenanceDataSource_Factory create(j<NetworkManager> jVar, j<n> jVar2) {
        return new RemoteMaintenanceDataSource_Factory(jVar, jVar2);
    }

    public static RemoteMaintenanceDataSource newInstance(NetworkManager networkManager, n nVar) {
        return new RemoteMaintenanceDataSource(networkManager, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteMaintenanceDataSource m274get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get(), (n) this.crashHelperProvider.get());
    }
}
