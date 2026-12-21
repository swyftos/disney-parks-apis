package com.go.disney.disneycruise.fcm;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FcmTokenData_Factory implements Factory<FcmTokenData> {
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private FcmTokenData_Factory(Provider<SharedPreferences> provider) {
        this.sharedPreferencesProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FcmTokenData m1129get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get());
    }

    public static FcmTokenData_Factory create(Provider<SharedPreferences> provider) {
        return new FcmTokenData_Factory(provider);
    }

    public static FcmTokenData newInstance(SharedPreferences sharedPreferences) {
        return new FcmTokenData(sharedPreferences);
    }
}
