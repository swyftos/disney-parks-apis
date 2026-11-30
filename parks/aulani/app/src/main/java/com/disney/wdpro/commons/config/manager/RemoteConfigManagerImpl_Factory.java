package com.disney.wdpro.commons.config.manager;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class RemoteConfigManagerImpl_Factory implements Factory<RemoteConfigManagerImpl> {
    private final Provider<RemoteConfigApiClient> apiClientProvider;
    private final Provider<Vendomatic> vendomaticProvider;

    public RemoteConfigManagerImpl_Factory(Provider<RemoteConfigApiClient> provider, Provider<Vendomatic> provider2) {
        this.apiClientProvider = provider;
        this.vendomaticProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManagerImpl m429get() {
        return provideInstance(this.apiClientProvider, this.vendomaticProvider);
    }

    public static RemoteConfigManagerImpl provideInstance(Provider<RemoteConfigApiClient> provider, Provider<Vendomatic> provider2) {
        return new RemoteConfigManagerImpl((RemoteConfigApiClient) provider.get(), (Vendomatic) provider2.get());
    }

    public static RemoteConfigManagerImpl_Factory create(Provider<RemoteConfigApiClient> provider, Provider<Vendomatic> provider2) {
        return new RemoteConfigManagerImpl_Factory(provider, provider2);
    }

    public static RemoteConfigManagerImpl newRemoteConfigManagerImpl(RemoteConfigApiClient remoteConfigApiClient, Vendomatic vendomatic) {
        return new RemoteConfigManagerImpl(remoteConfigApiClient, vendomatic);
    }
}
