package com.disney.wdpro.support;

import com.disney.wdpro.support.badging.BadgeCounterDao;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvideBadgeCounterDaoFactory implements Factory<BadgeCounterDao> {
    private final Provider<BadgeCounterDatabase> badgeCounterDatabaseProvider;
    private final SupportModule module;

    public SupportModule_ProvideBadgeCounterDaoFactory(SupportModule module, Provider<BadgeCounterDatabase> badgeCounterDatabaseProvider) {
        this.module = module;
        this.badgeCounterDatabaseProvider = badgeCounterDatabaseProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BadgeCounterDao m11get() {
        return provideInstance(this.module, this.badgeCounterDatabaseProvider);
    }

    public static BadgeCounterDao provideInstance(SupportModule module, Provider<BadgeCounterDatabase> badgeCounterDatabaseProvider) {
        return proxyProvideBadgeCounterDao(module, (BadgeCounterDatabase) badgeCounterDatabaseProvider.get());
    }

    public static SupportModule_ProvideBadgeCounterDaoFactory create(SupportModule module, Provider<BadgeCounterDatabase> badgeCounterDatabaseProvider) {
        return new SupportModule_ProvideBadgeCounterDaoFactory(module, badgeCounterDatabaseProvider);
    }

    public static BadgeCounterDao proxyProvideBadgeCounterDao(SupportModule instance, BadgeCounterDatabase badgeCounterDatabase) {
        return (BadgeCounterDao) Preconditions.checkNotNull(instance.provideBadgeCounterDao(badgeCounterDatabase), "Cannot return null from a non-@Nullable @Provides method");
    }
}
