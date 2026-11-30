package com.disney.wdpro.support.badging;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class BadgeCounterViewModel_Factory implements Factory<BadgeCounterViewModel> {
    private final Provider<BadgeCounterRepository> badgeCounterRepositoryProvider;

    public BadgeCounterViewModel_Factory(Provider<BadgeCounterRepository> badgeCounterRepositoryProvider) {
        this.badgeCounterRepositoryProvider = badgeCounterRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BadgeCounterViewModel m29get() {
        return provideInstance(this.badgeCounterRepositoryProvider);
    }

    public static BadgeCounterViewModel provideInstance(Provider<BadgeCounterRepository> badgeCounterRepositoryProvider) {
        return new BadgeCounterViewModel((BadgeCounterRepository) badgeCounterRepositoryProvider.get());
    }

    public static BadgeCounterViewModel_Factory create(Provider<BadgeCounterRepository> badgeCounterRepositoryProvider) {
        return new BadgeCounterViewModel_Factory(badgeCounterRepositoryProvider);
    }

    public static BadgeCounterViewModel newBadgeCounterViewModel(BadgeCounterRepository badgeCounterRepository) {
        return new BadgeCounterViewModel(badgeCounterRepository);
    }
}
