package com.disney.hkdlcore.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteStaticAssetsDataSource_Factory implements e<RemoteStaticAssetsDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteStaticAssetsDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteStaticAssetsDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteStaticAssetsDataSource_Factory(jVar);
    }

    public static RemoteStaticAssetsDataSource newInstance(NetworkManager networkManager) {
        return new RemoteStaticAssetsDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteStaticAssetsDataSource m277get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
