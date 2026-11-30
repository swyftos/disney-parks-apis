package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseBookingRepository_Factory implements Factory<FutureCruiseBookingRepository> {
    private final Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider;

    private FutureCruiseBookingRepository_Factory(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        this.futureCruiseLocalDataSourceProvider = futureCruiseLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseBookingRepository get() {
        return newInstance(this.futureCruiseLocalDataSourceProvider.get());
    }

    public static FutureCruiseBookingRepository_Factory create(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        return new FutureCruiseBookingRepository_Factory(futureCruiseLocalDataSourceProvider);
    }

    public static FutureCruiseBookingRepository newInstance(FutureCruiseLocalDataSource futureCruiseLocalDataSource) {
        return new FutureCruiseBookingRepository(futureCruiseLocalDataSource);
    }
}
