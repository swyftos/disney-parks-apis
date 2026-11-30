package com.disney.hkdlcore.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemotePaymentProfileDataSource_Factory implements e<RemotePaymentProfileDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemotePaymentProfileDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemotePaymentProfileDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemotePaymentProfileDataSource_Factory(jVar);
    }

    public static RemotePaymentProfileDataSource newInstance(NetworkManager networkManager) {
        return new RemotePaymentProfileDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemotePaymentProfileDataSource m275get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
