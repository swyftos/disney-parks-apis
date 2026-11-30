package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteProductPriceDataSource_Factory implements e<RemoteProductPriceDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteProductPriceDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteProductPriceDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteProductPriceDataSource_Factory(jVar);
    }

    public static RemoteProductPriceDataSource newInstance(NetworkManager networkManager) {
        return new RemoteProductPriceDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteProductPriceDataSource m18get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
