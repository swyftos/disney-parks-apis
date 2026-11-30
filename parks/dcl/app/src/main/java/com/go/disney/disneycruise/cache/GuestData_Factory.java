package com.go.disney.disneycruise.cache;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class GuestData_Factory implements Factory<GuestData> {
    private final Provider<KeyStoreHelper> keyStoreHelperProvider;
    private final Provider<AppMetricsHelper> metricsAnalyticsHelperProvider;
    private final Provider<SharedPreferences> prefsProvider;

    private GuestData_Factory(Provider<SharedPreferences> provider, Provider<KeyStoreHelper> provider2, Provider<AppMetricsHelper> provider3) {
        this.prefsProvider = provider;
        this.keyStoreHelperProvider = provider2;
        this.metricsAnalyticsHelperProvider = provider3;
    }

    @Override // javax.inject.Provider
    public GuestData get() {
        return newInstance(this.prefsProvider.get(), this.keyStoreHelperProvider.get(), this.metricsAnalyticsHelperProvider.get());
    }

    public static GuestData_Factory create(Provider<SharedPreferences> provider, Provider<KeyStoreHelper> provider2, Provider<AppMetricsHelper> provider3) {
        return new GuestData_Factory(provider, provider2, provider3);
    }

    public static GuestData newInstance(SharedPreferences sharedPreferences, KeyStoreHelper keyStoreHelper, AppMetricsHelper appMetricsHelper) {
        return new GuestData(sharedPreferences, keyStoreHelper, appMetricsHelper);
    }
}
