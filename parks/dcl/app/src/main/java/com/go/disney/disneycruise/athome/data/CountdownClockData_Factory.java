package com.go.disney.disneycruise.athome.data;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class CountdownClockData_Factory implements Factory<CountdownClockData> {
    private final Provider<SharedPreferences> prefsProvider;

    private CountdownClockData_Factory(Provider<SharedPreferences> prefsProvider) {
        this.prefsProvider = prefsProvider;
    }

    @Override // javax.inject.Provider
    public CountdownClockData get() {
        return newInstance(this.prefsProvider.get());
    }

    public static CountdownClockData_Factory create(Provider<SharedPreferences> prefsProvider) {
        return new CountdownClockData_Factory(prefsProvider);
    }

    public static CountdownClockData newInstance(SharedPreferences prefs) {
        return new CountdownClockData(prefs);
    }
}
