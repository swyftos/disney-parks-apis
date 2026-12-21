package com.go.disney.disneycruise.athome.data;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeGuestData_Factory implements Factory<AtHomeGuestData> {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private AtHomeGuestData_Factory(Provider<SharedPreferences> sharedPreferencesProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.sharedPreferencesProvider = sharedPreferencesProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeGuestData m231get() {
        return newInstance((SharedPreferences) this.sharedPreferencesProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }

    public static AtHomeGuestData_Factory create(Provider<SharedPreferences> sharedPreferencesProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeGuestData_Factory(sharedPreferencesProvider, authenticationManagerProvider);
    }

    public static AtHomeGuestData newInstance(SharedPreferences sharedPreferences, AuthenticationManager authenticationManager) {
        return new AtHomeGuestData(sharedPreferences, authenticationManager);
    }
}
