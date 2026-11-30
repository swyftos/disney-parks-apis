package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteProductInventoryDataSource_Factory implements e<RemoteProductInventoryDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteProductInventoryDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteProductInventoryDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteProductInventoryDataSource_Factory(jVar);
    }

    public static RemoteProductInventoryDataSource newInstance(NetworkManager networkManager) {
        return new RemoteProductInventoryDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteProductInventoryDataSource m16get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
