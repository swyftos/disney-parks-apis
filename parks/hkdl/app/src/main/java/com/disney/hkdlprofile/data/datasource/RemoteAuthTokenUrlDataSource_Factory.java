package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteAuthTokenUrlDataSource_Factory implements e<RemoteAuthTokenUrlDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteAuthTokenUrlDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteAuthTokenUrlDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteAuthTokenUrlDataSource_Factory(jVar);
    }

    public static RemoteAuthTokenUrlDataSource newInstance(NetworkManager networkManager) {
        return new RemoteAuthTokenUrlDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteAuthTokenUrlDataSource m5get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
