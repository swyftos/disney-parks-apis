package com.go.disney.disneycruise.fcm;

import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FcmTokenData_Factory implements Factory<FcmTokenData> {
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private FcmTokenData_Factory(Provider<SharedPreferences> provider) {
        this.sharedPreferencesProvider = provider;
    }

    @Override // javax.inject.Provider
    public FcmTokenData get() {
        return newInstance(this.sharedPreferencesProvider.get());
    }

    public static FcmTokenData_Factory create(Provider<SharedPreferences> provider) {
        return new FcmTokenData_Factory(provider);
    }

    public static FcmTokenData newInstance(SharedPreferences sharedPreferences) {
        return new FcmTokenData(sharedPreferences);
    }
}
