package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteQrCodeDataSource_Factory implements e<RemoteQrCodeDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteQrCodeDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteQrCodeDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteQrCodeDataSource_Factory(jVar);
    }

    public static RemoteQrCodeDataSource newInstance(NetworkManager networkManager) {
        return new RemoteQrCodeDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteQrCodeDataSource m12get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
