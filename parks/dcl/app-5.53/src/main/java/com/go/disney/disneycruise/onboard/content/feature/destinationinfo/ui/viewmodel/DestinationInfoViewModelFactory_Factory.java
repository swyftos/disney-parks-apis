package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.analytics.DestinationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DestinationInfoViewModelFactory_Factory implements Factory<DestinationInfoViewModelFactory> {
    private final Provider<DestinationInfoAnalytics> analyticsProvider;
    private final Provider<DestinationInfoRepository> repositoryProvider;

    private DestinationInfoViewModelFactory_Factory(Provider<DestinationInfoRepository> repositoryProvider, Provider<DestinationInfoAnalytics> analyticsProvider) {
        this.repositoryProvider = repositoryProvider;
        this.analyticsProvider = analyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DestinationInfoViewModelFactory m1288get() {
        return newInstance((DestinationInfoRepository) this.repositoryProvider.get(), (DestinationInfoAnalytics) this.analyticsProvider.get());
    }

    public static DestinationInfoViewModelFactory_Factory create(Provider<DestinationInfoRepository> repositoryProvider, Provider<DestinationInfoAnalytics> analyticsProvider) {
        return new DestinationInfoViewModelFactory_Factory(repositoryProvider, analyticsProvider);
    }

    public static DestinationInfoViewModelFactory newInstance(DestinationInfoRepository repository, DestinationInfoAnalytics analytics) {
        return new DestinationInfoViewModelFactory(repository, analytics);
    }
}
