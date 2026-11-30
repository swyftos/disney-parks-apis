package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeExploreHomeViewModelFactory_Factory implements Factory<AtHomeExploreHomeViewModelFactory> {
    private final Provider<AtHomeAnalytics> analyticsProvider;
    private final Provider<ExploreRepository> exploreRepositoryProvider;

    private AtHomeExploreHomeViewModelFactory_Factory(Provider<AtHomeAnalytics> analyticsProvider, Provider<ExploreRepository> exploreRepositoryProvider) {
        this.analyticsProvider = analyticsProvider;
        this.exploreRepositoryProvider = exploreRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeExploreHomeViewModelFactory get() {
        return newInstance(this.analyticsProvider.get(), this.exploreRepositoryProvider.get());
    }

    public static AtHomeExploreHomeViewModelFactory_Factory create(Provider<AtHomeAnalytics> analyticsProvider, Provider<ExploreRepository> exploreRepositoryProvider) {
        return new AtHomeExploreHomeViewModelFactory_Factory(analyticsProvider, exploreRepositoryProvider);
    }

    public static AtHomeExploreHomeViewModelFactory newInstance(AtHomeAnalytics analytics, ExploreRepository exploreRepository) {
        return new AtHomeExploreHomeViewModelFactory(analytics, exploreRepository);
    }
}
