package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteProductListDataSource_Factory implements e<RemoteProductListDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteProductListDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteProductListDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteProductListDataSource_Factory(jVar);
    }

    public static RemoteProductListDataSource newInstance(NetworkManager networkManager) {
        return new RemoteProductListDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteProductListDataSource m17get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
