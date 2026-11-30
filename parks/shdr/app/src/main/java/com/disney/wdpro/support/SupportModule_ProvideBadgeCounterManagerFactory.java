package com.disney.wdpro.support;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.badging.BadgeCounterRepository;
import com.disney.wdpro.support.badging.BadgeCounterRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SupportModule_ProvideBadgeCounterManagerFactory implements Factory {
    private final Provider<BadgeCounterRepositoryImpl> badgesManagerImplProvider;
    private final SupportModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public SupportModule_ProvideBadgeCounterManagerFactory(SupportModule supportModule, Provider<ProxyFactory> provider, Provider<BadgeCounterRepositoryImpl> provider2) {
        this.module = supportModule;
        this.proxyFactoryProvider = provider;
        this.badgesManagerImplProvider = provider2;
    }

    public static SupportModule_ProvideBadgeCounterManagerFactory create(SupportModule supportModule, Provider<ProxyFactory> provider, Provider<BadgeCounterRepositoryImpl> provider2) {
        return new SupportModule_ProvideBadgeCounterManagerFactory(supportModule, provider, provider2);
    }

    public static BadgeCounterRepository provideInstance(SupportModule supportModule, Provider<ProxyFactory> provider, Provider<BadgeCounterRepositoryImpl> provider2) {
        return proxyProvideBadgeCounterManager(supportModule, provider.get(), provider2.get());
    }

    public static BadgeCounterRepository proxyProvideBadgeCounterManager(SupportModule supportModule, ProxyFactory proxyFactory, BadgeCounterRepositoryImpl badgeCounterRepositoryImpl) {
        return (BadgeCounterRepository) Preconditions.checkNotNull(supportModule.provideBadgeCounterManager(proxyFactory, badgeCounterRepositoryImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public BadgeCounterRepository get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.badgesManagerImplProvider);
    }
}
