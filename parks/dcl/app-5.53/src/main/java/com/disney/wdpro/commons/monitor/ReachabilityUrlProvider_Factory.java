package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.settings.ReachabilityUrlSecretConfig;
import com.google.common.base.Optional;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ReachabilityUrlProvider_Factory implements Factory<ReachabilityUrlProvider> {
    private final Provider<CommonsEnvironment> commonsEnvironmentProvider;
    private final Provider<Optional<ReachabilityUrlSecretConfig>> configProvider;

    public ReachabilityUrlProvider_Factory(Provider<Optional<ReachabilityUrlSecretConfig>> provider, Provider<CommonsEnvironment> provider2) {
        this.configProvider = provider;
        this.commonsEnvironmentProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ReachabilityUrlProvider get() {
        return newInstance(this.configProvider.get(), this.commonsEnvironmentProvider.get());
    }

    public static ReachabilityUrlProvider_Factory create(Provider<Optional<ReachabilityUrlSecretConfig>> provider, Provider<CommonsEnvironment> provider2) {
        return new ReachabilityUrlProvider_Factory(provider, provider2);
    }

    public static ReachabilityUrlProvider newInstance(Optional<ReachabilityUrlSecretConfig> optional, CommonsEnvironment commonsEnvironment) {
        return new ReachabilityUrlProvider(optional, commonsEnvironment);
    }
}
