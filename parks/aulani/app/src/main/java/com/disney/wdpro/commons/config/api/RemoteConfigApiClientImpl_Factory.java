package com.disney.wdpro.commons.config.api;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class RemoteConfigApiClientImpl_Factory implements Factory<RemoteConfigApiClientImpl> {
    private final Provider<OAuthApiClient> oAuthApiClientProvider;
    private final Provider<RemoteConfigEnvironment> vendomaticEnvironmentProvider;

    public RemoteConfigApiClientImpl_Factory(Provider<RemoteConfigEnvironment> provider, Provider<OAuthApiClient> provider2) {
        this.vendomaticEnvironmentProvider = provider;
        this.oAuthApiClientProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigApiClientImpl m428get() {
        return provideInstance(this.vendomaticEnvironmentProvider, this.oAuthApiClientProvider);
    }

    public static RemoteConfigApiClientImpl provideInstance(Provider<RemoteConfigEnvironment> provider, Provider<OAuthApiClient> provider2) {
        return new RemoteConfigApiClientImpl((RemoteConfigEnvironment) provider.get(), (OAuthApiClient) provider2.get());
    }

    public static RemoteConfigApiClientImpl_Factory create(Provider<RemoteConfigEnvironment> provider, Provider<OAuthApiClient> provider2) {
        return new RemoteConfigApiClientImpl_Factory(provider, provider2);
    }

    public static RemoteConfigApiClientImpl newRemoteConfigApiClientImpl(RemoteConfigEnvironment remoteConfigEnvironment, OAuthApiClient oAuthApiClient) {
        return new RemoteConfigApiClientImpl(remoteConfigEnvironment, oAuthApiClient);
    }
}
