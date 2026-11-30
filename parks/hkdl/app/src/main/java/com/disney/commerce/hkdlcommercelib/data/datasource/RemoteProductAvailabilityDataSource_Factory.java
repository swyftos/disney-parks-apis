package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteProductAvailabilityDataSource_Factory implements e<RemoteProductAvailabilityDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteProductAvailabilityDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteProductAvailabilityDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteProductAvailabilityDataSource_Factory(jVar);
    }

    public static RemoteProductAvailabilityDataSource newInstance(NetworkManager networkManager) {
        return new RemoteProductAvailabilityDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteProductAvailabilityDataSource m15get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
