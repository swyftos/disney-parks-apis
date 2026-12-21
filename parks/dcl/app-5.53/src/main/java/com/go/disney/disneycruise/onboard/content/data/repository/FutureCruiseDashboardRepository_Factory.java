package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FutureCruiseDashboardRepository_Factory implements Factory<FutureCruiseDashboardRepository> {
    private final Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider;

    private FutureCruiseDashboardRepository_Factory(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        this.futureCruiseLocalDataSourceProvider = futureCruiseLocalDataSourceProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FutureCruiseDashboardRepository m1213get() {
        return newInstance((FutureCruiseLocalDataSource) this.futureCruiseLocalDataSourceProvider.get());
    }

    public static FutureCruiseDashboardRepository_Factory create(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        return new FutureCruiseDashboardRepository_Factory(futureCruiseLocalDataSourceProvider);
    }

    public static FutureCruiseDashboardRepository newInstance(FutureCruiseLocalDataSource futureCruiseLocalDataSource) {
        return new FutureCruiseDashboardRepository(futureCruiseLocalDataSource);
    }
}
