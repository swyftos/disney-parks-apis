package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseDashboardRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DashboardUseCasesImpl_Factory implements Factory<DashboardUseCasesImpl> {
    private final Provider<FutureCruiseDashboardRepository> bookingRepositoryProvider;
    private final Provider<DashboardMapper> dashboardMapperProvider;

    private DashboardUseCasesImpl_Factory(Provider<FutureCruiseDashboardRepository> bookingRepositoryProvider, Provider<DashboardMapper> dashboardMapperProvider) {
        this.bookingRepositoryProvider = bookingRepositoryProvider;
        this.dashboardMapperProvider = dashboardMapperProvider;
    }

    @Override // javax.inject.Provider
    public DashboardUseCasesImpl get() {
        return newInstance(this.bookingRepositoryProvider.get(), this.dashboardMapperProvider.get());
    }

    public static DashboardUseCasesImpl_Factory create(Provider<FutureCruiseDashboardRepository> bookingRepositoryProvider, Provider<DashboardMapper> dashboardMapperProvider) {
        return new DashboardUseCasesImpl_Factory(bookingRepositoryProvider, dashboardMapperProvider);
    }

    public static DashboardUseCasesImpl newInstance(FutureCruiseDashboardRepository bookingRepository, DashboardMapper dashboardMapper) {
        return new DashboardUseCasesImpl(bookingRepository, dashboardMapper);
    }
}
