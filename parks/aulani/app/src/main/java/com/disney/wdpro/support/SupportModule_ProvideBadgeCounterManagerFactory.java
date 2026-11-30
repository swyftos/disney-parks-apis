package com.disney.wdpro.support;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.badging.BadgeCounterRepository;
import com.disney.wdpro.support.badging.BadgeCounterRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvideBadgeCounterManagerFactory implements Factory<BadgeCounterRepository> {
    private final Provider<BadgeCounterRepositoryImpl> badgesManagerImplProvider;
    private final SupportModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public SupportModule_ProvideBadgeCounterManagerFactory(SupportModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<BadgeCounterRepositoryImpl> badgesManagerImplProvider) {
        this.module = module;
        this.proxyFactoryProvider = proxyFactoryProvider;
        this.badgesManagerImplProvider = badgesManagerImplProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BadgeCounterRepository m13get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.badgesManagerImplProvider);
    }

    public static BadgeCounterRepository provideInstance(SupportModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<BadgeCounterRepositoryImpl> badgesManagerImplProvider) {
        return proxyProvideBadgeCounterManager(module, (ProxyFactory) proxyFactoryProvider.get(), (BadgeCounterRepositoryImpl) badgesManagerImplProvider.get());
    }

    public static SupportModule_ProvideBadgeCounterManagerFactory create(SupportModule module, Provider<ProxyFactory> proxyFactoryProvider, Provider<BadgeCounterRepositoryImpl> badgesManagerImplProvider) {
        return new SupportModule_ProvideBadgeCounterManagerFactory(module, proxyFactoryProvider, badgesManagerImplProvider);
    }

    public static BadgeCounterRepository proxyProvideBadgeCounterManager(SupportModule instance, ProxyFactory proxyFactory, BadgeCounterRepositoryImpl badgesManagerImpl) {
        return (BadgeCounterRepository) Preconditions.checkNotNull(instance.provideBadgeCounterManager(proxyFactory, badgesManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }
}
