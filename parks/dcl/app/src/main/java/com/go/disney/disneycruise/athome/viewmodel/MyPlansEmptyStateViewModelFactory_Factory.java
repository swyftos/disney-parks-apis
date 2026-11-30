package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MyPlansEmptyStateViewModelFactory_Factory implements Factory<MyPlansEmptyStateViewModelFactory> {
    private final Provider<APIRepo> apiRepoProvider;
    private final Provider<AtHomeAnalytics> atHomeAnalyticsProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private MyPlansEmptyStateViewModelFactory_Factory(Provider<APIRepo> apiRepoProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        this.apiRepoProvider = apiRepoProvider;
        this.atHomeAnalyticsProvider = atHomeAnalyticsProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
    }

    @Override // javax.inject.Provider
    public MyPlansEmptyStateViewModelFactory get() {
        return newInstance(this.apiRepoProvider.get(), this.atHomeAnalyticsProvider.get(), this.voyageShipDataProvider.get(), this.atHomeGuestDataProvider.get(), this.atHomeConfigPreferenceProvider.get());
    }

    public static MyPlansEmptyStateViewModelFactory_Factory create(Provider<APIRepo> apiRepoProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        return new MyPlansEmptyStateViewModelFactory_Factory(apiRepoProvider, atHomeAnalyticsProvider, voyageShipDataProvider, atHomeGuestDataProvider, atHomeConfigPreferenceProvider);
    }

    public static MyPlansEmptyStateViewModelFactory newInstance(APIRepo apiRepo, AtHomeAnalytics atHomeAnalytics, VoyageShipData voyageShipData, AtHomeGuestData atHomeGuestData, AtHomeConfigPreference atHomeConfigPreference) {
        return new MyPlansEmptyStateViewModelFactory(apiRepo, atHomeAnalytics, voyageShipData, atHomeGuestData, atHomeConfigPreference);
    }
}
