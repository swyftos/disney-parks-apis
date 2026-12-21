package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel;

import com.go.disney.disneycruise.onboard.feature.analytics.VirtualQueueAnalytics;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VirtualQueueDebarkationTicketViewModelFactory_Factory implements Factory<VirtualQueueDebarkationTicketViewModelFactory> {
    private final Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final Provider<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private VirtualQueueDebarkationTicketViewModelFactory_Factory(Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider) {
        this.virtualQueueRepositoryProvider = virtualQueueRepositoryProvider;
        this.virtualQueueAnalyticsProvider = virtualQueueAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueDebarkationTicketViewModelFactory m1495get() {
        return newInstance((VirtualQueueRepository) this.virtualQueueRepositoryProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get());
    }

    public static VirtualQueueDebarkationTicketViewModelFactory_Factory create(Provider<VirtualQueueRepository> virtualQueueRepositoryProvider, Provider<VirtualQueueAnalytics> virtualQueueAnalyticsProvider) {
        return new VirtualQueueDebarkationTicketViewModelFactory_Factory(virtualQueueRepositoryProvider, virtualQueueAnalyticsProvider);
    }

    public static VirtualQueueDebarkationTicketViewModelFactory newInstance(VirtualQueueRepository virtualQueueRepository, VirtualQueueAnalytics virtualQueueAnalytics) {
        return new VirtualQueueDebarkationTicketViewModelFactory(virtualQueueRepository, virtualQueueAnalytics);
    }
}
