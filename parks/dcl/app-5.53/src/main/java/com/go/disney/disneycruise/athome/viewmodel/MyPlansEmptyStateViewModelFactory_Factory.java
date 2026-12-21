package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansEmptyStateViewModelFactory m530get() {
        return newInstance((APIRepo) this.apiRepoProvider.get(), (AtHomeAnalytics) this.atHomeAnalyticsProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get());
    }

    public static MyPlansEmptyStateViewModelFactory_Factory create(Provider<APIRepo> apiRepoProvider, Provider<AtHomeAnalytics> atHomeAnalyticsProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider) {
        return new MyPlansEmptyStateViewModelFactory_Factory(apiRepoProvider, atHomeAnalyticsProvider, voyageShipDataProvider, atHomeGuestDataProvider, atHomeConfigPreferenceProvider);
    }

    public static MyPlansEmptyStateViewModelFactory newInstance(APIRepo apiRepo, AtHomeAnalytics atHomeAnalytics, VoyageShipData voyageShipData, AtHomeGuestData atHomeGuestData, AtHomeConfigPreference atHomeConfigPreference) {
        return new MyPlansEmptyStateViewModelFactory(apiRepo, atHomeAnalytics, voyageShipData, atHomeGuestData, atHomeConfigPreference);
    }
}
