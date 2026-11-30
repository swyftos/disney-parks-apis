package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemotePricesCalculateDataSource_Factory implements e<RemotePricesCalculateDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemotePricesCalculateDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemotePricesCalculateDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemotePricesCalculateDataSource_Factory(jVar);
    }

    public static RemotePricesCalculateDataSource newInstance(NetworkManager networkManager) {
        return new RemotePricesCalculateDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemotePricesCalculateDataSource m14get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
