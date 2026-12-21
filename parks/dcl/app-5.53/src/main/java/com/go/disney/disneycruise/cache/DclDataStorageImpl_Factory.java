package com.go.disney.disneycruise.cache;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclDataStorageImpl_Factory implements Factory<DclDataStorageImpl> {
    private final Provider<SharedPreferences> prefsProvider;

    private DclDataStorageImpl_Factory(Provider<SharedPreferences> provider) {
        this.prefsProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclDataStorageImpl m563get() {
        return newInstance((SharedPreferences) this.prefsProvider.get());
    }

    public static DclDataStorageImpl_Factory create(Provider<SharedPreferences> provider) {
        return new DclDataStorageImpl_Factory(provider);
    }

    public static DclDataStorageImpl newInstance(SharedPreferences sharedPreferences) {
        return new DclDataStorageImpl(sharedPreferences);
    }
}
