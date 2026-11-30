package com.go.disney.disneycruise.cache;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VoyageShipData_Factory implements Factory<VoyageShipData> {
    private final Provider<SharedPreferences> prefsProvider;

    private VoyageShipData_Factory(Provider<SharedPreferences> provider) {
        this.prefsProvider = provider;
    }

    @Override // javax.inject.Provider
    public VoyageShipData get() {
        return newInstance(this.prefsProvider.get());
    }

    public static VoyageShipData_Factory create(Provider<SharedPreferences> provider) {
        return new VoyageShipData_Factory(provider);
    }

    public static VoyageShipData newInstance(SharedPreferences sharedPreferences) {
        return new VoyageShipData(sharedPreferences);
    }
}
