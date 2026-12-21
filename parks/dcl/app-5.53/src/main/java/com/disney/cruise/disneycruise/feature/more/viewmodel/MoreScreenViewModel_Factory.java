package com.disney.cruise.disneycruise.feature.more.viewmodel;

import com.disney.cruise.disneycruise.analytics.MoreAnalytics;
import com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MoreScreenViewModel_Factory implements Factory<MoreScreenViewModel> {
    private final Provider<GuestData> guestDataProvider;
    private final Provider<GuestRepository> guestRepositoryProvider;
    private final Provider<MoreAnalytics> moreAnalyticsProvider;
    private final Provider<MoreScreenRepository> moreScreenRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<DclRouter> routerProvider;

    private MoreScreenViewModel_Factory(Provider<GuestRepository> guestRepositoryProvider, Provider<GuestData> guestDataProvider, Provider<DclRouter> routerProvider, Provider<MoreAnalytics> moreAnalyticsProvider, Provider<MoreScreenRepository> moreScreenRepositoryProvider, Provider<ResourceProvider> resourceProvider) {
        this.guestRepositoryProvider = guestRepositoryProvider;
        this.guestDataProvider = guestDataProvider;
        this.routerProvider = routerProvider;
        this.moreAnalyticsProvider = moreAnalyticsProvider;
        this.moreScreenRepositoryProvider = moreScreenRepositoryProvider;
        this.resourceProvider = resourceProvider;
    }

    @Override // javax.inject.Provider
    public MoreScreenViewModel get() {
        return newInstance(this.guestRepositoryProvider.get(), this.guestDataProvider.get(), this.routerProvider.get(), this.moreAnalyticsProvider.get(), this.moreScreenRepositoryProvider.get(), this.resourceProvider.get());
    }

    public static MoreScreenViewModel_Factory create(Provider<GuestRepository> guestRepositoryProvider, Provider<GuestData> guestDataProvider, Provider<DclRouter> routerProvider, Provider<MoreAnalytics> moreAnalyticsProvider, Provider<MoreScreenRepository> moreScreenRepositoryProvider, Provider<ResourceProvider> resourceProvider) {
        return new MoreScreenViewModel_Factory(guestRepositoryProvider, guestDataProvider, routerProvider, moreAnalyticsProvider, moreScreenRepositoryProvider, resourceProvider);
    }

    public static MoreScreenViewModel newInstance(GuestRepository guestRepository, GuestData guestData, DclRouter router, MoreAnalytics moreAnalytics, MoreScreenRepository moreScreenRepository, ResourceProvider resourceProvider) {
        return new MoreScreenViewModel(guestRepository, guestData, router, moreAnalytics, moreScreenRepository, resourceProvider);
    }
}
