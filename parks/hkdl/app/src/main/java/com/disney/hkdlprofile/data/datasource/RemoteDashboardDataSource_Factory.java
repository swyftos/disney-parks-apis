package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteDashboardDataSource_Factory implements e<RemoteDashboardDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteDashboardDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteDashboardDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteDashboardDataSource_Factory(jVar);
    }

    public static RemoteDashboardDataSource newInstance(NetworkManager networkManager) {
        return new RemoteDashboardDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteDashboardDataSource m7get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
