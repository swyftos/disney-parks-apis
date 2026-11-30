package com.go.disney.disneycruise.onboard.embarking;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeToOnboardSettings_Factory implements Factory<AtHomeToOnboardSettings> {
    private final Provider<SharedPreferences> preferencesProvider;

    private AtHomeToOnboardSettings_Factory(Provider<SharedPreferences> preferencesProvider) {
        this.preferencesProvider = preferencesProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeToOnboardSettings get() {
        return newInstance(this.preferencesProvider.get());
    }

    public static AtHomeToOnboardSettings_Factory create(Provider<SharedPreferences> preferencesProvider) {
        return new AtHomeToOnboardSettings_Factory(preferencesProvider);
    }

    public static AtHomeToOnboardSettings newInstance(SharedPreferences preferences) {
        return new AtHomeToOnboardSettings(preferences);
    }
}
