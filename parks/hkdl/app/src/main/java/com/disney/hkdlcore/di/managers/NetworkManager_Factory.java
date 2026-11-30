package com.disney.hkdlcore.di.managers;

import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.disney.hkdlcore.networks.NetworkClient;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class NetworkManager_Factory implements dl0.e<NetworkManager> {
    private final j<HKDLCoreEnvironmentProvider> envProvider;
    private final j<NetworkClient> networkClientProvider;

    private NetworkManager_Factory(j<NetworkClient> jVar, j<HKDLCoreEnvironmentProvider> jVar2) {
        this.networkClientProvider = jVar;
        this.envProvider = jVar2;
    }

    public static NetworkManager_Factory create(j<NetworkClient> jVar, j<HKDLCoreEnvironmentProvider> jVar2) {
        return new NetworkManager_Factory(jVar, jVar2);
    }

    public static NetworkManager newInstance(NetworkClient networkClient, HKDLCoreEnvironmentProvider hKDLCoreEnvironmentProvider) {
        return new NetworkManager(networkClient, hKDLCoreEnvironmentProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NetworkManager m322get() {
        return newInstance((NetworkClient) this.networkClientProvider.get(), (HKDLCoreEnvironmentProvider) this.envProvider.get());
    }
}
