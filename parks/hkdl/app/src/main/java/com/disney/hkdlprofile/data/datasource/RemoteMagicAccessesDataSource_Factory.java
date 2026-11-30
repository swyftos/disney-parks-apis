package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RemoteMagicAccessesDataSource_Factory implements e<RemoteMagicAccessesDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteMagicAccessesDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteMagicAccessesDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteMagicAccessesDataSource_Factory(jVar);
    }

    public static RemoteMagicAccessesDataSource newInstance(NetworkManager networkManager) {
        return new RemoteMagicAccessesDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteMagicAccessesDataSource m10get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
