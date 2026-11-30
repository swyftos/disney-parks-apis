package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteAuthTokenJWTDataSource_Factory implements e<RemoteAuthTokenJWTDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteAuthTokenJWTDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteAuthTokenJWTDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteAuthTokenJWTDataSource_Factory(jVar);
    }

    public static RemoteAuthTokenJWTDataSource newInstance(NetworkManager networkManager) {
        return new RemoteAuthTokenJWTDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteAuthTokenJWTDataSource m4get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
