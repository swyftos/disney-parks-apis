package com.go.disney.disneycruise.cache;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.util.KeyStoreHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class GuestData_Factory implements Factory<GuestData> {
    private final Provider<KeyStoreHelper> keyStoreHelperProvider;
    private final Provider<AppMetricsHelper> metricsAnalyticsHelperProvider;
    private final Provider<SharedPreferences> prefsProvider;

    private GuestData_Factory(Provider<SharedPreferences> provider, Provider<KeyStoreHelper> provider2, Provider<AppMetricsHelper> provider3) {
        this.prefsProvider = provider;
        this.keyStoreHelperProvider = provider2;
        this.metricsAnalyticsHelperProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestData m564get() {
        return newInstance((SharedPreferences) this.prefsProvider.get(), (KeyStoreHelper) this.keyStoreHelperProvider.get(), (AppMetricsHelper) this.metricsAnalyticsHelperProvider.get());
    }

    public static GuestData_Factory create(Provider<SharedPreferences> provider, Provider<KeyStoreHelper> provider2, Provider<AppMetricsHelper> provider3) {
        return new GuestData_Factory(provider, provider2, provider3);
    }

    public static GuestData newInstance(SharedPreferences sharedPreferences, KeyStoreHelper keyStoreHelper, AppMetricsHelper appMetricsHelper) {
        return new GuestData(sharedPreferences, keyStoreHelper, appMetricsHelper);
    }
}
