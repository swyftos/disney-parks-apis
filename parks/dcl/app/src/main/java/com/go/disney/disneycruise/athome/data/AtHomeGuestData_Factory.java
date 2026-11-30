package com.go.disney.disneycruise.athome.data;

import android.content.SharedPreferences;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeGuestData_Factory implements Factory<AtHomeGuestData> {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<SharedPreferences> sharedPreferencesProvider;

    private AtHomeGuestData_Factory(Provider<SharedPreferences> sharedPreferencesProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.sharedPreferencesProvider = sharedPreferencesProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeGuestData get() {
        return newInstance(this.sharedPreferencesProvider.get(), this.authenticationManagerProvider.get());
    }

    public static AtHomeGuestData_Factory create(Provider<SharedPreferences> sharedPreferencesProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeGuestData_Factory(sharedPreferencesProvider, authenticationManagerProvider);
    }

    public static AtHomeGuestData newInstance(SharedPreferences sharedPreferences, AuthenticationManager authenticationManager) {
        return new AtHomeGuestData(sharedPreferences, authenticationManager);
    }
}
