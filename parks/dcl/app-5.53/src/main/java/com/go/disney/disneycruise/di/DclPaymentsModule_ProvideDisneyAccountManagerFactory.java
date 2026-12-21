package com.go.disney.disneycruise.di;

import android.content.Context;
import com.disney.wdpro.httpclient.AuthenticationAnalyticsHelper;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideDisneyAccountManagerFactory implements Factory<DisneyAccountManager> {
    private final Provider<AuthConfig> authConfigProvider;
    private final Provider<AuthenticatorListener> authListenerProvider;
    private final Provider<AuthenticationAnalyticsHelper> authenticationAnalyticsHelperProvider;
    private final Provider<Context> contextProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideDisneyAccountManagerFactory(DclPaymentsModule dclPaymentsModule, Provider<Context> provider, Provider<AuthConfig> provider2, Provider<AuthenticatorListener> provider3, Provider<AuthenticationAnalyticsHelper> provider4) {
        this.module = dclPaymentsModule;
        this.contextProvider = provider;
        this.authConfigProvider = provider2;
        this.authListenerProvider = provider3;
        this.authenticationAnalyticsHelperProvider = provider4;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyAccountManager m1104get() {
        return provideDisneyAccountManager(this.module, (Context) this.contextProvider.get(), (AuthConfig) this.authConfigProvider.get(), (AuthenticatorListener) this.authListenerProvider.get(), (AuthenticationAnalyticsHelper) this.authenticationAnalyticsHelperProvider.get());
    }

    public static DclPaymentsModule_ProvideDisneyAccountManagerFactory create(DclPaymentsModule dclPaymentsModule, Provider<Context> provider, Provider<AuthConfig> provider2, Provider<AuthenticatorListener> provider3, Provider<AuthenticationAnalyticsHelper> provider4) {
        return new DclPaymentsModule_ProvideDisneyAccountManagerFactory(dclPaymentsModule, provider, provider2, provider3, provider4);
    }

    public static DisneyAccountManager provideDisneyAccountManager(DclPaymentsModule dclPaymentsModule, Context context, AuthConfig authConfig, AuthenticatorListener authenticatorListener, AuthenticationAnalyticsHelper authenticationAnalyticsHelper) {
        return (DisneyAccountManager) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideDisneyAccountManager(context, authConfig, authenticatorListener, authenticationAnalyticsHelper));
    }
}
