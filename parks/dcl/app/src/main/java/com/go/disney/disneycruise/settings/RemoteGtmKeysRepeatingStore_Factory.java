package com.go.disney.disneycruise.settings;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class RemoteGtmKeysRepeatingStore_Factory implements Factory<RemoteGtmKeysRepeatingStore> {
    private final Provider<SharedPreferences> preferencesProvider;

    private RemoteGtmKeysRepeatingStore_Factory(Provider<SharedPreferences> provider) {
        this.preferencesProvider = provider;
    }

    @Override // javax.inject.Provider
    public RemoteGtmKeysRepeatingStore get() {
        return newInstance(this.preferencesProvider.get());
    }

    public static RemoteGtmKeysRepeatingStore_Factory create(Provider<SharedPreferences> provider) {
        return new RemoteGtmKeysRepeatingStore_Factory(provider);
    }

    public static RemoteGtmKeysRepeatingStore newInstance(SharedPreferences sharedPreferences) {
        return new RemoteGtmKeysRepeatingStore(sharedPreferences);
    }
}
