package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;

/* JADX INFO: loaded from: classes22.dex */
public final class n4 implements jm0.e<AuthenticationManager> {
    private final jm0.j<com.disney.wdpro.httpclient.a> authAnalyticsHelperProvider;
    private final jm0.j<AuthenticationApiClient> authApiClientProvider;
    private final jm0.j<m40.a> authListenerProvider;
    private final jm0.j<AuthenticationDataProvider> authenticationDataProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<DisneyAccountManager> disneyAccountManagerProvider;
    private final jm0.j<AuthEnvironment> environmentProvider;
    private final m4 module;
    private final jm0.j<UserMinimumProfileProvider> userMinimumProfileProvider;

    private n4(m4 m4Var, jm0.j<Context> jVar, jm0.j<DisneyAccountManager> jVar2, jm0.j<AuthEnvironment> jVar3, jm0.j<AuthenticationApiClient> jVar4, jm0.j<m40.a> jVar5, jm0.j<AuthenticationDataProvider> jVar6, jm0.j<UserMinimumProfileProvider> jVar7, jm0.j<com.disney.wdpro.httpclient.a> jVar8) {
        this.module = m4Var;
        this.contextProvider = jVar;
        this.disneyAccountManagerProvider = jVar2;
        this.environmentProvider = jVar3;
        this.authApiClientProvider = jVar4;
        this.authListenerProvider = jVar5;
        this.authenticationDataProvider = jVar6;
        this.userMinimumProfileProvider = jVar7;
        this.authAnalyticsHelperProvider = jVar8;
    }

    public static n4 a(m4 m4Var, jm0.j<Context> jVar, jm0.j<DisneyAccountManager> jVar2, jm0.j<AuthEnvironment> jVar3, jm0.j<AuthenticationApiClient> jVar4, jm0.j<m40.a> jVar5, jm0.j<AuthenticationDataProvider> jVar6, jm0.j<UserMinimumProfileProvider> jVar7, jm0.j<com.disney.wdpro.httpclient.a> jVar8) {
        return new n4(m4Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static AuthenticationManager c(m4 m4Var, Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, m40.a aVar, AuthenticationDataProvider authenticationDataProvider, UserMinimumProfileProvider userMinimumProfileProvider, com.disney.wdpro.httpclient.a aVar2) {
        return (AuthenticationManager) jm0.i.e(m4Var.b(context, disneyAccountManager, authEnvironment, authenticationApiClient, aVar, authenticationDataProvider, userMinimumProfileProvider, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthenticationManager get() {
        return c(this.module, (Context) this.contextProvider.get(), (DisneyAccountManager) this.disneyAccountManagerProvider.get(), (AuthEnvironment) this.environmentProvider.get(), (AuthenticationApiClient) this.authApiClientProvider.get(), (m40.a) this.authListenerProvider.get(), (AuthenticationDataProvider) this.authenticationDataProvider.get(), (UserMinimumProfileProvider) this.userMinimumProfileProvider.get(), (com.disney.wdpro.httpclient.a) this.authAnalyticsHelperProvider.get());
    }
}
