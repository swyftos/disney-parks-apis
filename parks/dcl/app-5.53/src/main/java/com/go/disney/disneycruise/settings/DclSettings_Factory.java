package com.go.disney.disneycruise.settings;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclSettings_Factory implements Factory<DclSettings> {
    private final Provider<SharedPreferences> prefsProvider;
    private final Provider<RemoteGtmKeysRepeatingStore> remoteGtmKeysRepeatingStoreProvider;

    private DclSettings_Factory(Provider<SharedPreferences> provider, Provider<RemoteGtmKeysRepeatingStore> provider2) {
        this.prefsProvider = provider;
        this.remoteGtmKeysRepeatingStoreProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclSettings m1662get() {
        return newInstance((SharedPreferences) this.prefsProvider.get(), (RemoteGtmKeysRepeatingStore) this.remoteGtmKeysRepeatingStoreProvider.get());
    }

    public static DclSettings_Factory create(Provider<SharedPreferences> provider, Provider<RemoteGtmKeysRepeatingStore> provider2) {
        return new DclSettings_Factory(provider, provider2);
    }

    public static DclSettings newInstance(SharedPreferences sharedPreferences, RemoteGtmKeysRepeatingStore remoteGtmKeysRepeatingStore) {
        return new DclSettings(sharedPreferences, remoteGtmKeysRepeatingStore);
    }
}
