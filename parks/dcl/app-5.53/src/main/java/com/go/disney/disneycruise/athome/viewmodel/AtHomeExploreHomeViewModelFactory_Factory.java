package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeExploreHomeViewModelFactory_Factory implements Factory<AtHomeExploreHomeViewModelFactory> {
    private final Provider<AtHomeAnalytics> analyticsProvider;
    private final Provider<ExploreRepository> exploreRepositoryProvider;

    private AtHomeExploreHomeViewModelFactory_Factory(Provider<AtHomeAnalytics> analyticsProvider, Provider<ExploreRepository> exploreRepositoryProvider) {
        this.analyticsProvider = analyticsProvider;
        this.exploreRepositoryProvider = exploreRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeExploreHomeViewModelFactory m512get() {
        return newInstance((AtHomeAnalytics) this.analyticsProvider.get(), (ExploreRepository) this.exploreRepositoryProvider.get());
    }

    public static AtHomeExploreHomeViewModelFactory_Factory create(Provider<AtHomeAnalytics> analyticsProvider, Provider<ExploreRepository> exploreRepositoryProvider) {
        return new AtHomeExploreHomeViewModelFactory_Factory(analyticsProvider, exploreRepositoryProvider);
    }

    public static AtHomeExploreHomeViewModelFactory newInstance(AtHomeAnalytics analytics, ExploreRepository exploreRepository) {
        return new AtHomeExploreHomeViewModelFactory(analytics, exploreRepository);
    }
}
