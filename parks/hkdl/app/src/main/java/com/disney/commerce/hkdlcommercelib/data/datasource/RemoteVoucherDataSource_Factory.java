package com.disney.commerce.hkdlcommercelib.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteVoucherDataSource_Factory implements e<RemoteVoucherDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteVoucherDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteVoucherDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteVoucherDataSource_Factory(jVar);
    }

    public static RemoteVoucherDataSource newInstance(NetworkManager networkManager) {
        return new RemoteVoucherDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteVoucherDataSource m19get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
