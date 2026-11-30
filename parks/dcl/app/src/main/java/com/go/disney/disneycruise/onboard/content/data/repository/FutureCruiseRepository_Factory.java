package com.go.disney.disneycruise.onboard.content.data.repository;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource;
import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.remote.ContentApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureCruiseRepository_Factory implements Factory<FutureCruiseRepository> {
    private final Provider<ContentApiClient> contentApiClientProvider;
    private final Provider<DashboardMapper> dashboardMapperProvider;
    private final Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider;

    private FutureCruiseRepository_Factory(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider, Provider<ContentApiClient> contentApiClientProvider, Provider<DashboardMapper> dashboardMapperProvider) {
        this.futureCruiseLocalDataSourceProvider = futureCruiseLocalDataSourceProvider;
        this.contentApiClientProvider = contentApiClientProvider;
        this.dashboardMapperProvider = dashboardMapperProvider;
    }

    @Override // javax.inject.Provider
    public FutureCruiseRepository get() {
        return newInstance(this.futureCruiseLocalDataSourceProvider.get(), this.contentApiClientProvider.get(), this.dashboardMapperProvider.get());
    }

    public static FutureCruiseRepository_Factory create(Provider<FutureCruiseLocalDataSource> futureCruiseLocalDataSourceProvider, Provider<ContentApiClient> contentApiClientProvider, Provider<DashboardMapper> dashboardMapperProvider) {
        return new FutureCruiseRepository_Factory(futureCruiseLocalDataSourceProvider, contentApiClientProvider, dashboardMapperProvider);
    }

    public static FutureCruiseRepository newInstance(FutureCruiseLocalDataSource futureCruiseLocalDataSource, ContentApiClient contentApiClient, DashboardMapper dashboardMapper) {
        return new FutureCruiseRepository(futureCruiseLocalDataSource, contentApiClient, dashboardMapper);
    }
}
