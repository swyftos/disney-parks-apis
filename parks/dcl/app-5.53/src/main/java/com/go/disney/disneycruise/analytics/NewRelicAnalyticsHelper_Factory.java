package com.go.disney.disneycruise.analytics;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NewRelicAnalyticsHelper_Factory implements Factory<NewRelicAnalyticsHelper> {
    private final Provider<ParkAppConfiguration> appConfigurationProvider;

    private NewRelicAnalyticsHelper_Factory(Provider<ParkAppConfiguration> provider) {
        this.appConfigurationProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NewRelicAnalyticsHelper m10get() {
        return newInstance((ParkAppConfiguration) this.appConfigurationProvider.get());
    }

    public static NewRelicAnalyticsHelper_Factory create(Provider<ParkAppConfiguration> provider) {
        return new NewRelicAnalyticsHelper_Factory(provider);
    }

    public static NewRelicAnalyticsHelper newInstance(ParkAppConfiguration parkAppConfiguration) {
        return new NewRelicAnalyticsHelper(parkAppConfiguration);
    }
}
