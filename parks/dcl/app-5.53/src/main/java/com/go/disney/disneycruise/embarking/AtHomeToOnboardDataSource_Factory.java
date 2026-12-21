package com.go.disney.disneycruise.embarking;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeToOnboardDataSource_Factory implements Factory<AtHomeToOnboardDataSource> {
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private AtHomeToOnboardDataSource_Factory(Provider<SharedPreferences> provider) {
        this.sharedPreferencesProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeToOnboardDataSource m1128get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get());
    }

    public static AtHomeToOnboardDataSource_Factory create(Provider<SharedPreferences> provider) {
        return new AtHomeToOnboardDataSource_Factory(provider);
    }

    public static AtHomeToOnboardDataSource newInstance(SharedPreferences sharedPreferences) {
        return new AtHomeToOnboardDataSource(sharedPreferences);
    }
}
