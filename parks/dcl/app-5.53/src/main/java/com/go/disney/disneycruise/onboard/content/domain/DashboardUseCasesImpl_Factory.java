package com.go.disney.disneycruise.onboard.content.domain;

import com.go.disney.disneycruise.onboard.content.data.mapper.DashboardMapper;
import com.go.disney.disneycruise.onboard.content.data.repository.FutureCruiseDashboardRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DashboardUseCasesImpl_Factory implements Factory<DashboardUseCasesImpl> {
    private final Provider<FutureCruiseDashboardRepository> bookingRepositoryProvider;
    private final Provider<DashboardMapper> dashboardMapperProvider;

    private DashboardUseCasesImpl_Factory(Provider<FutureCruiseDashboardRepository> bookingRepositoryProvider, Provider<DashboardMapper> dashboardMapperProvider) {
        this.bookingRepositoryProvider = bookingRepositoryProvider;
        this.dashboardMapperProvider = dashboardMapperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DashboardUseCasesImpl m1234get() {
        return newInstance((FutureCruiseDashboardRepository) this.bookingRepositoryProvider.get(), (DashboardMapper) this.dashboardMapperProvider.get());
    }

    public static DashboardUseCasesImpl_Factory create(Provider<FutureCruiseDashboardRepository> bookingRepositoryProvider, Provider<DashboardMapper> dashboardMapperProvider) {
        return new DashboardUseCasesImpl_Factory(bookingRepositoryProvider, dashboardMapperProvider);
    }

    public static DashboardUseCasesImpl newInstance(FutureCruiseDashboardRepository bookingRepository, DashboardMapper dashboardMapper) {
        return new DashboardUseCasesImpl(bookingRepository, dashboardMapper);
    }
}
