package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualQueueViewModelFactory_Factory implements Factory<VirtualQueueViewModelFactory> {
    private final Provider<DclRouter> dclRouterProvider;
    private final Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider;
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final Provider<VirtualQueueCardIntroAnimationCache> virtualQueueCardIntroAnimationCacheProvider;
    private final Provider<VirtualQueueFeatureSettings> virtualQueueFeatureSettingsProvider;
    private final Provider<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private VirtualQueueViewModelFactory_Factory(Provider<ResourceProvider> resourceProvider, Provider<VirtualQueueFeatureSettings> virtualQueueFeatureSettingsProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider, Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<DclRouter> dclRouterProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider, Provider<VirtualQueueCardIntroAnimationCache> virtualQueueCardIntroAnimationCacheProvider) {
        this.resourceProvider = resourceProvider;
        this.virtualQueueFeatureSettingsProvider = virtualQueueFeatureSettingsProvider;
        this.refreshSchedulerLiveDataProvider = refreshSchedulerLiveDataProvider;
        this.virtualQueueRepositoryProvider = virtualQueueRepositoryProvider;
        this.dclRouterProvider = dclRouterProvider;
        this.virtualQueueAnalyticsProvider = virtualQueueAnalyticsProvider;
        this.virtualQueueCardIntroAnimationCacheProvider = virtualQueueCardIntroAnimationCacheProvider;
    }

    @Override // javax.inject.Provider
    public VirtualQueueViewModelFactory get() {
        return newInstance(this.resourceProvider.get(), this.virtualQueueFeatureSettingsProvider.get(), this.refreshSchedulerLiveDataProvider.get(), this.virtualQueueRepositoryProvider.get(), this.dclRouterProvider.get(), this.virtualQueueAnalyticsProvider.get(), this.virtualQueueCardIntroAnimationCacheProvider.get());
    }

    public static VirtualQueueViewModelFactory_Factory create(Provider<ResourceProvider> resourceProvider, Provider<VirtualQueueFeatureSettings> virtualQueueFeatureSettingsProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider, Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<DclRouter> dclRouterProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider, Provider<VirtualQueueCardIntroAnimationCache> virtualQueueCardIntroAnimationCacheProvider) {
        return new VirtualQueueViewModelFactory_Factory(resourceProvider, virtualQueueFeatureSettingsProvider, refreshSchedulerLiveDataProvider, virtualQueueRepositoryProvider, dclRouterProvider, virtualQueueAnalyticsProvider, virtualQueueCardIntroAnimationCacheProvider);
    }

    public static VirtualQueueViewModelFactory newInstance(ResourceProvider resourceProvider, VirtualQueueFeatureSettings virtualQueueFeatureSettings, RefreshSchedulerLiveData refreshSchedulerLiveData, VirtualQueueRepository virtualQueueRepository, DclRouter dclRouter, VirtualQueueAnalytics virtualQueueAnalytics, VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache) {
        return new VirtualQueueViewModelFactory(resourceProvider, virtualQueueFeatureSettings, refreshSchedulerLiveData, virtualQueueRepository, dclRouter, virtualQueueAnalytics, virtualQueueCardIntroAnimationCache);
    }
}
