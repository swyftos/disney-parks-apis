package com.go.disney.disneycruise.athome.ewcs;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class EwcsIntegrationAnalytics_Factory implements Factory<EwcsIntegrationAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<ConsentTokenErrorClassifier> errorClassifierProvider;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;

    private EwcsIntegrationAnalytics_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ConsentTokenErrorClassifier> errorClassifierProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.parkAppConfigurationProvider = parkAppConfigurationProvider;
        this.errorClassifierProvider = errorClassifierProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EwcsIntegrationAnalytics m318get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ConsentTokenErrorClassifier) this.errorClassifierProvider.get());
    }

    public static EwcsIntegrationAnalytics_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<ParkAppConfiguration> parkAppConfigurationProvider, Provider<ConsentTokenErrorClassifier> errorClassifierProvider) {
        return new EwcsIntegrationAnalytics_Factory(appMetricsHelperProvider, parkAppConfigurationProvider, errorClassifierProvider);
    }

    public static EwcsIntegrationAnalytics newInstance(AppMetricsHelper appMetricsHelper, ParkAppConfiguration parkAppConfiguration, ConsentTokenErrorClassifier errorClassifier) {
        return new EwcsIntegrationAnalytics(appMetricsHelper, parkAppConfiguration, errorClassifier);
    }
}
