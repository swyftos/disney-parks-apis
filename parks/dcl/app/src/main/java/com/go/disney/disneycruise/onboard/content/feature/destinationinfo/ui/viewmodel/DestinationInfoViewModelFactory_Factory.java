package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel;

import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.analytics.DestinationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.DestinationInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DestinationInfoViewModelFactory_Factory implements Factory<DestinationInfoViewModelFactory> {
    private final Provider<DestinationInfoAnalytics> analyticsProvider;
    private final Provider<DestinationInfoRepository> repositoryProvider;

    private DestinationInfoViewModelFactory_Factory(Provider<DestinationInfoRepository> repositoryProvider, Provider<DestinationInfoAnalytics> analyticsProvider) {
        this.repositoryProvider = repositoryProvider;
        this.analyticsProvider = analyticsProvider;
    }

    @Override // javax.inject.Provider
    public DestinationInfoViewModelFactory get() {
        return newInstance(this.repositoryProvider.get(), this.analyticsProvider.get());
    }

    public static DestinationInfoViewModelFactory_Factory create(Provider<DestinationInfoRepository> repositoryProvider, Provider<DestinationInfoAnalytics> analyticsProvider) {
        return new DestinationInfoViewModelFactory_Factory(repositoryProvider, analyticsProvider);
    }

    public static DestinationInfoViewModelFactory newInstance(DestinationInfoRepository repository, DestinationInfoAnalytics analytics) {
        return new DestinationInfoViewModelFactory(repository, analytics);
    }
}
