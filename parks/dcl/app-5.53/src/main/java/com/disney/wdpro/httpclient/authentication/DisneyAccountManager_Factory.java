package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DisneyAccountManager_Factory implements Factory<DisneyAccountManager> {
    private final Provider<AuthConfig> authConfigProvider;
    private final Provider<AuthenticatorListener> authListenerProvider;
    private final Provider<AuthenticationAnalyticsHelper> authenticationAnalyticsHelperProvider;
    private final Provider<Context> contextProvider;
    private final Provider<UserDataStorage> userDataStorageProvider;

    public DisneyAccountManager_Factory(Provider<Context> provider, Provider<AuthConfig> provider2, Provider<AuthenticatorListener> provider3, Provider<AuthenticationAnalyticsHelper> provider4, Provider<UserDataStorage> provider5) {
        this.contextProvider = provider;
        this.authConfigProvider = provider2;
        this.authListenerProvider = provider3;
        this.authenticationAnalyticsHelperProvider = provider4;
        this.userDataStorageProvider = provider5;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyAccountManager m9748get() {
        return newInstance((Context) this.contextProvider.get(), (AuthConfig) this.authConfigProvider.get(), (AuthenticatorListener) this.authListenerProvider.get(), (AuthenticationAnalyticsHelper) this.authenticationAnalyticsHelperProvider.get(), (UserDataStorage) this.userDataStorageProvider.get());
    }

    public static DisneyAccountManager_Factory create(Provider<Context> provider, Provider<AuthConfig> provider2, Provider<AuthenticatorListener> provider3, Provider<AuthenticationAnalyticsHelper> provider4, Provider<UserDataStorage> provider5) {
        return new DisneyAccountManager_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static DisneyAccountManager newInstance(Context context, AuthConfig authConfig, AuthenticatorListener authenticatorListener, AuthenticationAnalyticsHelper authenticationAnalyticsHelper, UserDataStorage userDataStorage) {
        return new DisneyAccountManager(context, authConfig, authenticatorListener, authenticationAnalyticsHelper, userDataStorage);
    }
}
