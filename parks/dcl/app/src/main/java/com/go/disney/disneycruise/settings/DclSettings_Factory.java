package com.go.disney.disneycruise.settings;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclSettings_Factory implements Factory<DclSettings> {
    private final Provider<SharedPreferences> prefsProvider;
    private final Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;

    private DclSettings_Factory(Provider<SharedPreferences> provider, Provider<RemoteGtmKeysRepeatingStore> provider2) {
        this.prefsProvider = provider;
        this.remoteGtmKeysRepeatingStoreProvider = provider2;
    }

    @Override // javax.inject.Provider
    public DclSettings get() {
        return newInstance(this.prefsProvider.get(), this.remoteGtmKeysRepeatingStoreProvider.get());
    }

    public static DclSettings_Factory create(Provider<SharedPreferences> provider, Provider<RemoteGtmKeysRepeatingStore> provider2) {
        return new DclSettings_Factory(provider, provider2);
    }

    public static DclSettings newInstance(SharedPreferences sharedPreferences, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        return new DclSettings(sharedPreferences, remoteGtmKeysRepeatingStore);
    }
}
