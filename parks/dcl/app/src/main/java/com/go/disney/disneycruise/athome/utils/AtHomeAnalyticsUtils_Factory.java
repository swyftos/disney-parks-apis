package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeAnalyticsUtils_Factory implements Factory<AtHomeAnalyticsUtils> {
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;

    private AtHomeAnalyticsUtils_Factory(Provider<ReservationsRepository> reservationsRepositoryProvider) {
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeAnalyticsUtils get() {
        return newInstance(this.reservationsRepositoryProvider.get());
    }

    public static AtHomeAnalyticsUtils_Factory create(Provider<ReservationsRepository> reservationsRepositoryProvider) {
        return new AtHomeAnalyticsUtils_Factory(reservationsRepositoryProvider);
    }

    public static AtHomeAnalyticsUtils newInstance(ReservationsRepository reservationsRepository) {
        return new AtHomeAnalyticsUtils(reservationsRepository);
    }
}
