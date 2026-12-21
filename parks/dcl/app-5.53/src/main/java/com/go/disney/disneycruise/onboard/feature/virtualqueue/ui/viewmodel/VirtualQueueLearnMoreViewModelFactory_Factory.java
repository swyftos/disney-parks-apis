package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualQueueLearnMoreViewModelFactory_Factory implements Factory<VirtualQueueLearnMoreViewModelFactory> {
    private final Provider<ResourceProvider> resourceProvider;
    private final Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final Provider<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private VirtualQueueLearnMoreViewModelFactory_Factory(Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<ResourceProvider> resourceProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider) {
        this.virtualQueueRepositoryProvider = virtualQueueRepositoryProvider;
        this.resourceProvider = resourceProvider;
        this.virtualQueueAnalyticsProvider = virtualQueueAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueLearnMoreViewModelFactory m1498get() {
        return newInstance((VirtualQueueRepository) this.virtualQueueRepositoryProvider.get(), (ResourceProvider) this.resourceProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
    }

    public static VirtualQueueLearnMoreViewModelFactory_Factory create(Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<ResourceProvider> resourceProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider) {
        return new VirtualQueueLearnMoreViewModelFactory_Factory(virtualQueueRepositoryProvider, resourceProvider, virtualQueueAnalyticsProvider);
    }

    public static VirtualQueueLearnMoreViewModelFactory newInstance(VirtualQueueRepository virtualQueueRepository, ResourceProvider resourceProvider, VirtualQueueAnalytics virtualQueueAnalytics) {
        return new VirtualQueueLearnMoreViewModelFactory(virtualQueueRepository, resourceProvider, virtualQueueAnalytics);
    }
}
