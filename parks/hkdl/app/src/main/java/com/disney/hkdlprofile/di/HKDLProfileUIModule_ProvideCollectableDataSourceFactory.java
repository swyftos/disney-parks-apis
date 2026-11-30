package com.disney.hkdlprofile.di;

import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlprofile.data.datasource.RemoteCollectableDataSource;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvideCollectableDataSourceFactory implements e<RemoteCollectableDataSource> {
    private final HKDLProfileUIModule module;
    private final j<NetworkManager> networkManagerProvider;

    private HKDLProfileUIModule_ProvideCollectableDataSourceFactory(HKDLProfileUIModule hKDLProfileUIModule, j<NetworkManager> jVar) {
        this.module = hKDLProfileUIModule;
        this.networkManagerProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvideCollectableDataSourceFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<NetworkManager> jVar) {
        return new HKDLProfileUIModule_ProvideCollectableDataSourceFactory(hKDLProfileUIModule, jVar);
    }

    public static RemoteCollectableDataSource provideCollectableDataSource(HKDLProfileUIModule hKDLProfileUIModule, NetworkManager networkManager) {
        return (RemoteCollectableDataSource) i.e(hKDLProfileUIModule.provideCollectableDataSource(networkManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteCollectableDataSource m28get() {
        return provideCollectableDataSource(this.module, (NetworkManager) this.networkManagerProvider.get());
    }
}
