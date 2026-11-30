package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteCollectableDataSource_Factory implements e<RemoteCollectableDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteCollectableDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteCollectableDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteCollectableDataSource_Factory(jVar);
    }

    public static RemoteCollectableDataSource newInstance(NetworkManager networkManager) {
        return new RemoteCollectableDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteCollectableDataSource m6get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
