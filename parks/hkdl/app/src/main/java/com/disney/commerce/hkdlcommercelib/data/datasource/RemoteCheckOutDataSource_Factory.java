package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteCheckOutDataSource_Factory implements e<RemoteCheckOutDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteCheckOutDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteCheckOutDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteCheckOutDataSource_Factory(jVar);
    }

    public static RemoteCheckOutDataSource newInstance(NetworkManager networkManager) {
        return new RemoteCheckOutDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteCheckOutDataSource m13get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
