package com.go.disney.disneycruise.embarking;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeToOnboardDataSource_Factory implements Factory<AtHomeToOnboardDataSource> {
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private AtHomeToOnboardDataSource_Factory(Provider<SharedPreferences> provider) {
        this.sharedPreferencesProvider = provider;
    }

    @Override // javax.inject.Provider
    public AtHomeToOnboardDataSource get() {
        return newInstance(this.sharedPreferencesProvider.get());
    }

    public static AtHomeToOnboardDataSource_Factory create(Provider<SharedPreferences> provider) {
        return new AtHomeToOnboardDataSource_Factory(provider);
    }

    public static AtHomeToOnboardDataSource newInstance(SharedPreferences sharedPreferences) {
        return new AtHomeToOnboardDataSource(sharedPreferences);
    }
}
