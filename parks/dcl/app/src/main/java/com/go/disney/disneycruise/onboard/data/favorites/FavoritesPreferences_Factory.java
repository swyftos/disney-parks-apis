package com.go.disney.disneycruise.onboard.data.favorites;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FavoritesPreferences_Factory implements Factory<FavoritesPreferences> {
    private final Provider<SharedPreferences> preferencesProvider;

    private FavoritesPreferences_Factory(Provider<SharedPreferences> preferencesProvider) {
        this.preferencesProvider = preferencesProvider;
    }

    @Override // javax.inject.Provider
    public FavoritesPreferences get() {
        return newInstance(this.preferencesProvider.get());
    }

    public static FavoritesPreferences_Factory create(Provider<SharedPreferences> preferencesProvider) {
        return new FavoritesPreferences_Factory(preferencesProvider);
    }

    public static FavoritesPreferences newInstance(SharedPreferences preferences) {
        return new FavoritesPreferences(preferences);
    }
}
