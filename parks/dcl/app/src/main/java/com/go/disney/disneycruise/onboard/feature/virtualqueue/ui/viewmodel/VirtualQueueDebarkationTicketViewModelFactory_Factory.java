package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VirtualQueueDebarkationTicketViewModelFactory_Factory implements Factory<VirtualQueueDebarkationTicketViewModelFactory> {
    private final Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final Provider<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private VirtualQueueDebarkationTicketViewModelFactory_Factory(Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider) {
        this.virtualQueueRepositoryProvider = virtualQueueRepositoryProvider;
        this.virtualQueueAnalyticsProvider = virtualQueueAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public VirtualQueueDebarkationTicketViewModelFactory get() {
        return newInstance(this.virtualQueueRepositoryProvider.get(), this.virtualQueueAnalyticsProvider.get());
    }

    public static VirtualQueueDebarkationTicketViewModelFactory_Factory create(Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider) {
        return new VirtualQueueDebarkationTicketViewModelFactory_Factory(virtualQueueRepositoryProvider, virtualQueueAnalyticsProvider);
    }

    public static VirtualQueueDebarkationTicketViewModelFactory newInstance(VirtualQueueRepository virtualQueueRepository, VirtualQueueAnalytics virtualQueueAnalytics) {
        return new VirtualQueueDebarkationTicketViewModelFactory(virtualQueueRepository, virtualQueueAnalytics);
    }
}
