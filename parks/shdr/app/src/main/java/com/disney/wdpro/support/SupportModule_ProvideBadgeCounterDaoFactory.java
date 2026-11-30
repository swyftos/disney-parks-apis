package com.disney.wdpro.support;

import com.disney.wdpro.support.badging.BadgeCounterDao;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class SupportModule_ProvideBadgeCounterDaoFactory implements Factory {
    private final Provider<BadgeCounterDatabase> badgeCounterDatabaseProvider;
    private final SupportModule module;

    public SupportModule_ProvideBadgeCounterDaoFactory(SupportModule supportModule, Provider<BadgeCounterDatabase> provider) {
        this.module = supportModule;
        this.badgeCounterDatabaseProvider = provider;
    }

    public static SupportModule_ProvideBadgeCounterDaoFactory create(SupportModule supportModule, Provider<BadgeCounterDatabase> provider) {
        return new SupportModule_ProvideBadgeCounterDaoFactory(supportModule, provider);
    }

    public static BadgeCounterDao provideInstance(SupportModule supportModule, Provider<BadgeCounterDatabase> provider) {
        return proxyProvideBadgeCounterDao(supportModule, provider.get());
    }

    public static BadgeCounterDao proxyProvideBadgeCounterDao(SupportModule supportModule, BadgeCounterDatabase badgeCounterDatabase) {
        return (BadgeCounterDao) Preconditions.checkNotNull(supportModule.provideBadgeCounterDao(badgeCounterDatabase), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public BadgeCounterDao get() {
        return provideInstance(this.module, this.badgeCounterDatabaseProvider);
    }
}
