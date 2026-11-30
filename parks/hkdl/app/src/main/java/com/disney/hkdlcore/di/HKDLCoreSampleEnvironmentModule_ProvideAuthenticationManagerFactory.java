package com.disney.hkdlcore.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.UserDataProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideAuthenticationManagerFactory implements e<AuthenticationManager> {
    private final j<DisneyAccountManager> accountManagerProvider;
    private final j<AuthenticationApiClient> apiClientProvider;
    private final j<AuthEnvironment> authEnvironmentProvider;
    private final j<com.disney.wdpro.httpclient.a> authenticationAnalyticsHelperProvider;
    private final j<AuthenticationDataProvider> authenticationDataProvider;
    private final j<AuthenticatorListener> authenticatorListenerProvider;
    private final j<Context> contextProvider;
    private final HKDLCoreSampleEnvironmentModule module;
    private final j<UserDataProvider<?>> userDataProvider;

    private HKDLCoreSampleEnvironmentModule_ProvideAuthenticationManagerFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<Context> jVar, j<DisneyAccountManager> jVar2, j<AuthEnvironment> jVar3, j<AuthenticationApiClient> jVar4, j<AuthenticatorListener> jVar5, j<AuthenticationDataProvider> jVar6, j<UserDataProvider<?>> jVar7, j<com.disney.wdpro.httpclient.a> jVar8) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.contextProvider = jVar;
        this.accountManagerProvider = jVar2;
        this.authEnvironmentProvider = jVar3;
        this.apiClientProvider = jVar4;
        this.authenticatorListenerProvider = jVar5;
        this.authenticationDataProvider = jVar6;
        this.userDataProvider = jVar7;
        this.authenticationAnalyticsHelperProvider = jVar8;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideAuthenticationManagerFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<Context> jVar, j<DisneyAccountManager> jVar2, j<AuthEnvironment> jVar3, j<AuthenticationApiClient> jVar4, j<AuthenticatorListener> jVar5, j<AuthenticationDataProvider> jVar6, j<UserDataProvider<?>> jVar7, j<com.disney.wdpro.httpclient.a> jVar8) {
        return new HKDLCoreSampleEnvironmentModule_ProvideAuthenticationManagerFactory(hKDLCoreSampleEnvironmentModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static AuthenticationManager provideAuthenticationManager(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, AuthenticatorListener authenticatorListener, AuthenticationDataProvider authenticationDataProvider, UserDataProvider<?> userDataProvider, com.disney.wdpro.httpclient.a aVar) {
        return (AuthenticationManager) i.e(hKDLCoreSampleEnvironmentModule.provideAuthenticationManager(context, disneyAccountManager, authEnvironment, authenticationApiClient, authenticatorListener, authenticationDataProvider, userDataProvider, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthenticationManager m307get() {
        return provideAuthenticationManager(this.module, (Context) this.contextProvider.get(), (DisneyAccountManager) this.accountManagerProvider.get(), (AuthEnvironment) this.authEnvironmentProvider.get(), (AuthenticationApiClient) this.apiClientProvider.get(), (AuthenticatorListener) this.authenticatorListenerProvider.get(), (AuthenticationDataProvider) this.authenticationDataProvider.get(), (UserDataProvider) this.userDataProvider.get(), (com.disney.wdpro.httpclient.a) this.authenticationAnalyticsHelperProvider.get());
    }
}
