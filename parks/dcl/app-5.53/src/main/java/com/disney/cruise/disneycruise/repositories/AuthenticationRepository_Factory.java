package com.disney.cruise.disneycruise.repositories;

import com.disney.cruise.disneycruise.repositories.sources.AuthenticationRemoteDataSource;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AuthenticationRepository_Factory implements Factory<AuthenticationRepository> {
    private final Provider<AuthenticationRemoteDataSource> authenticationRemoteDataSourceProvider;
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider;

    private AuthenticationRepository_Factory(Provider<GuestData> guestDataProvider, Provider<AuthenticationRemoteDataSource> authenticationRemoteDataSourceProvider, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider, Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider) {
        this.guestDataProvider = guestDataProvider;
        this.authenticationRemoteDataSourceProvider = authenticationRemoteDataSourceProvider;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
        this.onBoardMetricsAnalyticsHelperProvider = onBoardMetricsAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public AuthenticationRepository get() {
        return newInstance(this.guestDataProvider.get(), this.authenticationRemoteDataSourceProvider.get(), this.dclOnBoardAnalyticsHelperProvider.get(), this.onBoardMetricsAnalyticsHelperProvider.get());
    }

    public static AuthenticationRepository_Factory create(Provider<GuestData> guestDataProvider, Provider<AuthenticationRemoteDataSource> authenticationRemoteDataSourceProvider, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider, Provider<OnBoardMetricsAnalyticsHelper> onBoardMetricsAnalyticsHelperProvider) {
        return new AuthenticationRepository_Factory(guestDataProvider, authenticationRemoteDataSourceProvider, dclOnBoardAnalyticsHelperProvider, onBoardMetricsAnalyticsHelperProvider);
    }

    public static AuthenticationRepository newInstance(GuestData guestData, AuthenticationRemoteDataSource authenticationRemoteDataSource, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        return new AuthenticationRepository(guestData, authenticationRemoteDataSource, dclOnBoardAnalyticsHelper, onBoardMetricsAnalyticsHelper);
    }
}
