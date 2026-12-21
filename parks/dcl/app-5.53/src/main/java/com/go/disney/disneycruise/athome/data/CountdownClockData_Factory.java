package com.go.disney.disneycruise.athome.data;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class CountdownClockData_Factory implements Factory<CountdownClockData> {
    private final Provider<SharedPreferences> prefsProvider;

    private CountdownClockData_Factory(Provider<SharedPreferences> prefsProvider) {
        this.prefsProvider = prefsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CountdownClockData m232get() {
        return newInstance((SharedPreferences) this.prefsProvider.get());
    }

    public static CountdownClockData_Factory create(Provider<SharedPreferences> prefsProvider) {
        return new CountdownClockData_Factory(prefsProvider);
    }

    public static CountdownClockData newInstance(SharedPreferences prefs) {
        return new CountdownClockData(prefs);
    }
}
