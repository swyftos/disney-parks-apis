package com.go.disney.disneycruise.athome.um;

import android.app.Application;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeNotificationsManager_Factory implements Factory<AtHomeNotificationsManager> {
    private final Provider<Application> applicationProvider;
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;

    private AtHomeNotificationsManager_Factory(Provider<Application> applicationProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        this.applicationProvider = applicationProvider;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeNotificationsManager m474get() {
        return newInstance((Application) this.applicationProvider.get(), (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }

    public static AtHomeNotificationsManager_Factory create(Provider<Application> applicationProvider, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<AuthenticationManager> authenticationManagerProvider) {
        return new AtHomeNotificationsManager_Factory(applicationProvider, atHomeConfigPreferenceProvider, authenticationManagerProvider);
    }

    public static AtHomeNotificationsManager newInstance(Application application, AtHomeConfigPreference atHomeConfigPreference, AuthenticationManager authenticationManager) {
        return new AtHomeNotificationsManager(application, atHomeConfigPreference, authenticationManager);
    }
}
