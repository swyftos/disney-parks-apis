package com.go.disney.disneycruise.athome.utils;

import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeAnalyticsUtils_Factory implements Factory<AtHomeAnalyticsUtils> {
    private final Provider<ReservationsRepository> reservationsRepositoryProvider;

    private AtHomeAnalyticsUtils_Factory(Provider<ReservationsRepository> reservationsRepositoryProvider) {
        this.reservationsRepositoryProvider = reservationsRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeAnalyticsUtils m479get() {
        return newInstance((ReservationsRepository) this.reservationsRepositoryProvider.get());
    }

    public static AtHomeAnalyticsUtils_Factory create(Provider<ReservationsRepository> reservationsRepositoryProvider) {
        return new AtHomeAnalyticsUtils_Factory(reservationsRepositoryProvider);
    }

    public static AtHomeAnalyticsUtils newInstance(ReservationsRepository reservationsRepository) {
        return new AtHomeAnalyticsUtils(reservationsRepository);
    }
}
