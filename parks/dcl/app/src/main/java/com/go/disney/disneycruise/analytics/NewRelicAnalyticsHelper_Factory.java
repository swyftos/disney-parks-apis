package com.go.disney.disneycruise.analytics;

import com.disney.wdpro.commons.ParkAppConfiguration;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class NewRelicAnalyticsHelper_Factory implements Factory<NewRelicAnalyticsHelper> {
    private final Provider<ParkAppConfiguration> appConfigurationProvider;

    private NewRelicAnalyticsHelper_Factory(Provider<ParkAppConfiguration> provider) {
        this.appConfigurationProvider = provider;
    }

    @Override // javax.inject.Provider
    public NewRelicAnalyticsHelper get() {
        return newInstance(this.appConfigurationProvider.get());
    }

    public static NewRelicAnalyticsHelper_Factory create(Provider<ParkAppConfiguration> provider) {
        return new NewRelicAnalyticsHelper_Factory(provider);
    }

    public static NewRelicAnalyticsHelper newInstance(ParkAppConfiguration parkAppConfiguration) {
        return new NewRelicAnalyticsHelper(parkAppConfiguration);
    }
}
