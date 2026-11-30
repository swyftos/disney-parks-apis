package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteLoginDataSource_Factory implements e<RemoteLoginDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteLoginDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteLoginDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteLoginDataSource_Factory(jVar);
    }

    public static RemoteLoginDataSource newInstance(NetworkManager networkManager) {
        return new RemoteLoginDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteLoginDataSource m8get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
