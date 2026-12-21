package com.go.disney.disneycruise.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideAuthenticationManagerFactory implements Factory<AuthenticationManager> {
    private final Provider<AuthenticationApiClient> authApiClientProvider;
    private final Provider<AuthEnvironment> authEnvironmentProvider;
    private final Provider<AuthenticatorListener> authListenerProvider;
    private final Provider<AuthenticationDataProvider> authenticationDataProvider;
    private final Provider<Context> contextProvider;
    private final Provider<DisneyAccountManager> disneyAccountManagerProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAuthenticationManagerFactory(DclPaymentsModule dclPaymentsModule, Provider<Context> provider, Provider<DisneyAccountManager> provider2, Provider<AuthEnvironment> provider3, Provider<AuthenticationApiClient> provider4, Provider<AuthenticatorListener> provider5, Provider<AuthenticationDataProvider> provider6) {
        this.module = dclPaymentsModule;
        this.contextProvider = provider;
        this.disneyAccountManagerProvider = provider2;
        this.authEnvironmentProvider = provider3;
        this.authApiClientProvider = provider4;
        this.authListenerProvider = provider5;
        this.authenticationDataProvider = provider6;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationManager m1101get() {
        return provideAuthenticationManager(this.module, (Context) this.contextProvider.get(), (DisneyAccountManager) this.disneyAccountManagerProvider.get(), (AuthEnvironment) this.authEnvironmentProvider.get(), (AuthenticationApiClient) this.authApiClientProvider.get(), (AuthenticatorListener) this.authListenerProvider.get(), (AuthenticationDataProvider) this.authenticationDataProvider.get());
    }

    public static DclPaymentsModule_ProvideAuthenticationManagerFactory create(DclPaymentsModule dclPaymentsModule, Provider<Context> provider, Provider<DisneyAccountManager> provider2, Provider<AuthEnvironment> provider3, Provider<AuthenticationApiClient> provider4, Provider<AuthenticatorListener> provider5, Provider<AuthenticationDataProvider> provider6) {
        return new DclPaymentsModule_ProvideAuthenticationManagerFactory(dclPaymentsModule, provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static AuthenticationManager provideAuthenticationManager(DclPaymentsModule dclPaymentsModule, Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, AuthenticatorListener authenticatorListener, AuthenticationDataProvider authenticationDataProvider) {
        return (AuthenticationManager) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAuthenticationManager(context, disneyAccountManager, authEnvironment, authenticationApiClient, authenticatorListener, authenticationDataProvider));
    }
}
