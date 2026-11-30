package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseDashboardRepository_Factory implements Factory<FutureCruiseDashboardRepository> {
    private final Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider;

    private FutureCruiseDashboardRepository_Factory(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        this.futureCruiseLocalDataSourceProvider = futureCruiseLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseDashboardRepository get() {
        return newInstance(this.futureCruiseLocalDataSourceProvider.get());
    }

    public static FutureCruiseDashboardRepository_Factory create(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        return new FutureCruiseDashboardRepository_Factory(futureCruiseLocalDataSourceProvider);
    }

    public static FutureCruiseDashboardRepository newInstance(FutureCruiseLocalDataSource futureCruiseLocalDataSource) {
        return new FutureCruiseDashboardRepository(futureCruiseLocalDataSource);
    }
}
