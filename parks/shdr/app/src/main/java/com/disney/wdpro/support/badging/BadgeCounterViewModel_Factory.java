package com.disney.wdpro.support.badging;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class BadgeCounterViewModel_Factory implements Factory {
    private final Provider<BadgeCounterRepository> badgeCounterRepositoryProvider;

    public BadgeCounterViewModel_Factory(Provider<BadgeCounterRepository> provider) {
        this.badgeCounterRepositoryProvider = provider;
    }

    public static BadgeCounterViewModel_Factory create(Provider<BadgeCounterRepository> provider) {
        return new BadgeCounterViewModel_Factory(provider);
    }

    public static BadgeCounterViewModel newBadgeCounterViewModel(BadgeCounterRepository badgeCounterRepository) {
        return new BadgeCounterViewModel(badgeCounterRepository);
    }

    public static BadgeCounterViewModel provideInstance(Provider<BadgeCounterRepository> provider) {
        return new BadgeCounterViewModel(provider.get());
    }

    @Override // javax.inject.Provider
    public BadgeCounterViewModel get() {
        return provideInstance(this.badgeCounterRepositoryProvider);
    }
}
