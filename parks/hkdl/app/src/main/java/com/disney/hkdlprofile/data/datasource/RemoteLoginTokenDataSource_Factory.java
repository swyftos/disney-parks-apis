package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteLoginTokenDataSource_Factory implements e<RemoteLoginTokenDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteLoginTokenDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteLoginTokenDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteLoginTokenDataSource_Factory(jVar);
    }

    public static RemoteLoginTokenDataSource newInstance(NetworkManager networkManager) {
        return new RemoteLoginTokenDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteLoginTokenDataSource m9get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
