package com.go.disney.disneycruise.cache;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclDataStorageImpl_Factory implements Factory<DclDataStorageImpl> {
    private final Provider<SharedPreferences> prefsProvider;

    private DclDataStorageImpl_Factory(Provider<SharedPreferences> provider) {
        this.prefsProvider = provider;
    }

    @Override // javax.inject.Provider
    public DclDataStorageImpl get() {
        return newInstance(this.prefsProvider.get());
    }

    public static DclDataStorageImpl_Factory create(Provider<SharedPreferences> provider) {
        return new DclDataStorageImpl_Factory(provider);
    }

    public static DclDataStorageImpl newInstance(SharedPreferences sharedPreferences) {
        return new DclDataStorageImpl(sharedPreferences);
    }
}
