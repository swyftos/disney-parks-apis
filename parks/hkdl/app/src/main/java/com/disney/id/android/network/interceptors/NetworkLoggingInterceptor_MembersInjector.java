package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.logging.NetworkStumper;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class NetworkLoggingInterceptor_MembersInjector implements bl0.b<NetworkLoggingInterceptor> {
    private final j<NetworkStumper> stumperProvider;

    private NetworkLoggingInterceptor_MembersInjector(j<NetworkStumper> jVar) {
        this.stumperProvider = jVar;
    }

    public static bl0.b<NetworkLoggingInterceptor> create(j<NetworkStumper> jVar) {
        return new NetworkLoggingInterceptor_MembersInjector(jVar);
    }

    public static void injectStumper(NetworkLoggingInterceptor networkLoggingInterceptor, NetworkStumper networkStumper) {
        networkLoggingInterceptor.stumper = networkStumper;
    }

    public void injectMembers(NetworkLoggingInterceptor networkLoggingInterceptor) {
        injectStumper(networkLoggingInterceptor, (NetworkStumper) this.stumperProvider.get());
    }
}
