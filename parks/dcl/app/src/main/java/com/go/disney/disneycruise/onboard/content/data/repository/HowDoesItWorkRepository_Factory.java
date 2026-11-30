package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HowDoesItWorkRepository_Factory implements Factory<HowDoesItWorkRepository> {
    private final Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider;

    private HowDoesItWorkRepository_Factory(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        this.futureCruiseLocalDataSourceProvider = futureCruiseLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider
    public HowDoesItWorkRepository get() {
        return newInstance(this.futureCruiseLocalDataSourceProvider.get());
    }

    public static HowDoesItWorkRepository_Factory create(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider) {
        return new HowDoesItWorkRepository_Factory(futureCruiseLocalDataSourceProvider);
    }

    public static HowDoesItWorkRepository newInstance(FutureCruiseLocalDataSource futureCruiseLocalDataSource) {
        return new HowDoesItWorkRepository(futureCruiseLocalDataSource);
    }
}
