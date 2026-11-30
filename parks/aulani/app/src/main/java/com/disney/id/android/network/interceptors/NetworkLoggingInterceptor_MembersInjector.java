package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.logging.NetworkStumper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class NetworkLoggingInterceptor_MembersInjector implements MembersInjector<NetworkLoggingInterceptor> {
    private final Provider<NetworkStumper> stumperProvider;

    private NetworkLoggingInterceptor_MembersInjector(Provider<NetworkStumper> stumperProvider) {
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<NetworkLoggingInterceptor> create(Provider<NetworkStumper> stumperProvider) {
        return new NetworkLoggingInterceptor_MembersInjector(stumperProvider);
    }

    public void injectMembers(NetworkLoggingInterceptor instance) {
        injectStumper(instance, (NetworkStumper) this.stumperProvider.get());
    }

    public static void injectStumper(NetworkLoggingInterceptor instance, NetworkStumper stumper) {
        instance.stumper = stumper;
    }
}
