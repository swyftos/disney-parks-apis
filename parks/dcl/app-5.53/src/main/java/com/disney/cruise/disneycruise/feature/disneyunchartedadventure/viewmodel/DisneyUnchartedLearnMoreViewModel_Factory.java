package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel;

import com.disney.cruise.disneycruise.analytics.DisneyUnchartedAdventureAnalytics;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DisneyUnchartedLearnMoreViewModel_Factory implements Factory<DisneyUnchartedLearnMoreViewModel> {
    private final Provider<DisneyUnchartedAdventureAnalytics> disneyUnchartedAdventureAnalyticsProvider;
    private final Provider<DisneyUnchartedAdventureLearnMoreRepository> disneyUnchartedAdventureLearnMoreRepositoryProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<OnBoardDclRouter> routerProvider;

    private DisneyUnchartedLearnMoreViewModel_Factory(Provider<OnBoardDclRouter> routerProvider, Provider<ResourceProvider> resourceProvider, Provider<DisneyUnchartedAdventureLearnMoreRepository> disneyUnchartedAdventureLearnMoreRepositoryProvider, Provider<DisneyUnchartedAdventureAnalytics> disneyUnchartedAdventureAnalyticsProvider) {
        this.routerProvider = routerProvider;
        this.resourceProvider = resourceProvider;
        this.disneyUnchartedAdventureLearnMoreRepositoryProvider = disneyUnchartedAdventureLearnMoreRepositoryProvider;
        this.disneyUnchartedAdventureAnalyticsProvider = disneyUnchartedAdventureAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public DisneyUnchartedLearnMoreViewModel get() {
        return newInstance(this.routerProvider.get(), this.resourceProvider.get(), this.disneyUnchartedAdventureLearnMoreRepositoryProvider.get(), this.disneyUnchartedAdventureAnalyticsProvider.get());
    }

    public static DisneyUnchartedLearnMoreViewModel_Factory create(Provider<OnBoardDclRouter> routerProvider, Provider<ResourceProvider> resourceProvider, Provider<DisneyUnchartedAdventureLearnMoreRepository> disneyUnchartedAdventureLearnMoreRepositoryProvider, Provider<DisneyUnchartedAdventureAnalytics> disneyUnchartedAdventureAnalyticsProvider) {
        return new DisneyUnchartedLearnMoreViewModel_Factory(routerProvider, resourceProvider, disneyUnchartedAdventureLearnMoreRepositoryProvider, disneyUnchartedAdventureAnalyticsProvider);
    }

    public static DisneyUnchartedLearnMoreViewModel newInstance(OnBoardDclRouter router, ResourceProvider resourceProvider, DisneyUnchartedAdventureLearnMoreRepository disneyUnchartedAdventureLearnMoreRepository, DisneyUnchartedAdventureAnalytics disneyUnchartedAdventureAnalytics) {
        return new DisneyUnchartedLearnMoreViewModel(router, resourceProvider, disneyUnchartedAdventureLearnMoreRepository, disneyUnchartedAdventureAnalytics);
    }
}
