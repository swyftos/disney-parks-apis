package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteMeDataSource_Factory implements e<RemoteMeDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteMeDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteMeDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteMeDataSource_Factory(jVar);
    }

    public static RemoteMeDataSource newInstance(NetworkManager networkManager) {
        return new RemoteMeDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteMeDataSource m11get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
