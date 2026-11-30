package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.settings.ReachabilityUrlSecretConfig;
import com.google.common.base.Optional;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ReachabilityUrlProvider_Factory implements Factory<ReachabilityUrlProvider> {
    private final Provider<CommonsEnvironment> commonsEnvironmentProvider;
    private final Provider<Optional<ReachabilityUrlSecretConfig>> configProvider;

    public ReachabilityUrlProvider_Factory(Provider<Optional<ReachabilityUrlSecretConfig>> provider, Provider<CommonsEnvironment> provider2) {
        this.configProvider = provider;
        this.commonsEnvironmentProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReachabilityUrlProvider m461get() {
        return provideInstance(this.configProvider, this.commonsEnvironmentProvider);
    }

    public static ReachabilityUrlProvider provideInstance(Provider<Optional<ReachabilityUrlSecretConfig>> provider, Provider<CommonsEnvironment> provider2) {
        return new ReachabilityUrlProvider((Optional) provider.get(), (CommonsEnvironment) provider2.get());
    }

    public static ReachabilityUrlProvider_Factory create(Provider<Optional<ReachabilityUrlSecretConfig>> provider, Provider<CommonsEnvironment> provider2) {
        return new ReachabilityUrlProvider_Factory(provider, provider2);
    }

    public static ReachabilityUrlProvider newReachabilityUrlProvider(Optional<ReachabilityUrlSecretConfig> optional, CommonsEnvironment commonsEnvironment) {
        return new ReachabilityUrlProvider(optional, commonsEnvironment);
    }
}
