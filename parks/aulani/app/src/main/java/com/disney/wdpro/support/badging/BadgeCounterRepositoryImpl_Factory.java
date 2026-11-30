package com.disney.wdpro.support.badging;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class BadgeCounterRepositoryImpl_Factory implements Factory<BadgeCounterRepositoryImpl> {
    private final Provider<BadgeCounterDao> badgeCounterDaoProvider;
    private final Provider<BadgeCounterDatabase> databaseProvider;

    public BadgeCounterRepositoryImpl_Factory(Provider<BadgeCounterDatabase> databaseProvider, Provider<BadgeCounterDao> badgeCounterDaoProvider) {
        this.databaseProvider = databaseProvider;
        this.badgeCounterDaoProvider = badgeCounterDaoProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BadgeCounterRepositoryImpl m28get() {
        return provideInstance(this.databaseProvider, this.badgeCounterDaoProvider);
    }

    public static BadgeCounterRepositoryImpl provideInstance(Provider<BadgeCounterDatabase> databaseProvider, Provider<BadgeCounterDao> badgeCounterDaoProvider) {
        return new BadgeCounterRepositoryImpl((BadgeCounterDatabase) databaseProvider.get(), (BadgeCounterDao) badgeCounterDaoProvider.get());
    }

    public static BadgeCounterRepositoryImpl_Factory create(Provider<BadgeCounterDatabase> databaseProvider, Provider<BadgeCounterDao> badgeCounterDaoProvider) {
        return new BadgeCounterRepositoryImpl_Factory(databaseProvider, badgeCounterDaoProvider);
    }

    public static BadgeCounterRepositoryImpl newBadgeCounterRepositoryImpl(BadgeCounterDatabase database, BadgeCounterDao badgeCounterDao) {
        return new BadgeCounterRepositoryImpl(database, badgeCounterDao);
    }
}
