package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import com.disney.cruise.disneycruise.analytics.PrePopulationAnalytics;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LoadAtHomeDataViewModelFactory_Factory implements Factory<LoadAtHomeDataViewModelFactory> {
    private final Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider;
    private final Provider<BiometricsManager> biometricsManagerProvider;
    private final Provider<PrePopulationAnalytics> prePopulationAnalyticsProvider;

    private LoadAtHomeDataViewModelFactory_Factory(Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider, Provider<BiometricsManager> biometricsManagerProvider, Provider<PrePopulationAnalytics> prePopulationAnalyticsProvider) {
        this.atHomeToOnboardEmbarkingProvider = atHomeToOnboardEmbarkingProvider;
        this.biometricsManagerProvider = biometricsManagerProvider;
        this.prePopulationAnalyticsProvider = prePopulationAnalyticsProvider;
    }

    @Override // javax.inject.Provider
    public LoadAtHomeDataViewModelFactory get() {
        return newInstance(this.atHomeToOnboardEmbarkingProvider.get(), this.biometricsManagerProvider.get(), this.prePopulationAnalyticsProvider.get());
    }

    public static LoadAtHomeDataViewModelFactory_Factory create(Provider<AtHomeToOnboardEmbarking> atHomeToOnboardEmbarkingProvider, Provider<BiometricsManager> biometricsManagerProvider, Provider<PrePopulationAnalytics> prePopulationAnalyticsProvider) {
        return new LoadAtHomeDataViewModelFactory_Factory(atHomeToOnboardEmbarkingProvider, biometricsManagerProvider, prePopulationAnalyticsProvider);
    }

    public static LoadAtHomeDataViewModelFactory newInstance(AtHomeToOnboardEmbarking atHomeToOnboardEmbarking, BiometricsManager biometricsManager, PrePopulationAnalytics prePopulationAnalytics) {
        return new LoadAtHomeDataViewModelFactory(atHomeToOnboardEmbarking, biometricsManager, prePopulationAnalytics);
    }
}
