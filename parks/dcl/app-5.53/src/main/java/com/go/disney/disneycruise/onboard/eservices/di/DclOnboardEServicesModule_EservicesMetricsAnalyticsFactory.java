package com.go.disney.disneycruise.onboard.eservices.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnboardEServicesModule_EservicesMetricsAnalyticsFactory implements Factory<EservicesMetricsAnalytics> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final DclOnboardEServicesModule module;

    private DclOnboardEServicesModule_EservicesMetricsAnalyticsFactory(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<AppMetricsHelper> provider) {
        this.module = dclOnboardEServicesModule;
        this.appMetricsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EservicesMetricsAnalytics m1421get() {
        return eservicesMetricsAnalytics(this.module, (AppMetricsHelper) this.appMetricsHelperProvider.get());
    }

    public static DclOnboardEServicesModule_EservicesMetricsAnalyticsFactory create(DclOnboardEServicesModule dclOnboardEServicesModule, Provider<AppMetricsHelper> provider) {
        return new DclOnboardEServicesModule_EservicesMetricsAnalyticsFactory(dclOnboardEServicesModule, provider);
    }

    public static EservicesMetricsAnalytics eservicesMetricsAnalytics(DclOnboardEServicesModule dclOnboardEServicesModule, AppMetricsHelper appMetricsHelper) {
        return (EservicesMetricsAnalytics) Preconditions.checkNotNullFromProvides(dclOnboardEServicesModule.eservicesMetricsAnalytics(appMetricsHelper));
    }
}
