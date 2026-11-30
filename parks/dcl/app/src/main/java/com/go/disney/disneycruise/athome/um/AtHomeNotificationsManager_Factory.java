package com.go.disney.disneycruise.athome.um;

import android.app.Application;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeNotificationsManager_Factory implements Factory<AtHomeNotificationsManager> {
    private final Provider<Application> applicationProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;

    private AtHomeNotificationsManager_Factory(Provider<Application> applicationProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.applicationProvider = applicationProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    @Override // javax.inject.Provider
    public AtHomeNotificationsManager get() {
        return newInstance(this.applicationProvider.get(), this.atHomeConfigPreferenceProvider.get(), this.authenticationManagerProvider.get());
    }

    public static AtHomeNotificationsManager_Factory create(Provider<Application> applicationProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeNotificationsManager_Factory(applicationProvider, atHomeConfigPreferenceProvider, authenticationManagerProvider);
    }

    public static AtHomeNotificationsManager newInstance(Application application, AtHomeConfigPreference atHomeConfigPreference, AuthenticationManager authenticationManager) {
        return new AtHomeNotificationsManager(application, atHomeConfigPreference, authenticationManager);
    }
}
