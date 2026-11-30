package com.disney.hkdlprofile.di;

import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvideRemoteLoginDataSourceFactory implements e<RemoteLoginDataSource> {
    private final HKDLProfileUIModule module;
    private final j<NetworkManager> networkManagerProvider;

    private HKDLProfileUIModule_ProvideRemoteLoginDataSourceFactory(HKDLProfileUIModule hKDLProfileUIModule, j<NetworkManager> jVar) {
        this.module = hKDLProfileUIModule;
        this.networkManagerProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvideRemoteLoginDataSourceFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<NetworkManager> jVar) {
        return new HKDLProfileUIModule_ProvideRemoteLoginDataSourceFactory(hKDLProfileUIModule, jVar);
    }

    public static RemoteLoginDataSource provideRemoteLoginDataSource(HKDLProfileUIModule hKDLProfileUIModule, NetworkManager networkManager) {
        return (RemoteLoginDataSource) i.e(hKDLProfileUIModule.provideRemoteLoginDataSource(networkManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteLoginDataSource m34get() {
        return provideRemoteLoginDataSource(this.module, (NetworkManager) this.networkManagerProvider.get());
    }
}
