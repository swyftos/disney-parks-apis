package com.go.disney.disneycruise.settings;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class RemoteGtmKeysRepeatingStore_Factory implements Factory<RemoteGtmKeysRepeatingStore> {
    private final Provider<SharedPreferences> preferencesProvider;

    private RemoteGtmKeysRepeatingStore_Factory(Provider<SharedPreferences> provider) {
        this.preferencesProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteGtmKeysRepeatingStore m1663get() {
        return newInstance((SharedPreferences) this.preferencesProvider.get());
    }

    public static RemoteGtmKeysRepeatingStore_Factory create(Provider<SharedPreferences> provider) {
        return new RemoteGtmKeysRepeatingStore_Factory(provider);
    }

    public static RemoteGtmKeysRepeatingStore newInstance(SharedPreferences sharedPreferences) {
        return new RemoteGtmKeysRepeatingStore(sharedPreferences);
    }
}
