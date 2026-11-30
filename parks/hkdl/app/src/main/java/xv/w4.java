package xv;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w4 implements dl0.e<AuthenticationManager> {
    private final dl0.j<com.disney.wdpro.httpclient.a> authAnalyticsHelperProvider;
    private final dl0.j<AuthenticationApiClient> authApiClientProvider;
    private final dl0.j<g20.a> authListenerProvider;
    private final dl0.j<AuthenticationDataProvider> authenticationDataProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<DisneyAccountManager> disneyAccountManagerProvider;
    private final dl0.j<AuthEnvironment> environmentProvider;
    private final dl0.j<HKDLProfileConfiguration> hKDLProfileConfigurationProvider;
    private final v4 module;
    private final dl0.j<UserMinimumProfileProvider> userMinimumProfileProvider;

    private w4(v4 v4Var, dl0.j<Context> jVar, dl0.j<DisneyAccountManager> jVar2, dl0.j<AuthEnvironment> jVar3, dl0.j<AuthenticationApiClient> jVar4, dl0.j<g20.a> jVar5, dl0.j<AuthenticationDataProvider> jVar6, dl0.j<HKDLProfileConfiguration> jVar7, dl0.j<UserMinimumProfileProvider> jVar8, dl0.j<com.disney.wdpro.httpclient.a> jVar9) {
        this.module = v4Var;
        this.contextProvider = jVar;
        this.disneyAccountManagerProvider = jVar2;
        this.environmentProvider = jVar3;
        this.authApiClientProvider = jVar4;
        this.authListenerProvider = jVar5;
        this.authenticationDataProvider = jVar6;
        this.hKDLProfileConfigurationProvider = jVar7;
        this.userMinimumProfileProvider = jVar8;
        this.authAnalyticsHelperProvider = jVar9;
    }

    public static w4 a(v4 v4Var, dl0.j<Context> jVar, dl0.j<DisneyAccountManager> jVar2, dl0.j<AuthEnvironment> jVar3, dl0.j<AuthenticationApiClient> jVar4, dl0.j<g20.a> jVar5, dl0.j<AuthenticationDataProvider> jVar6, dl0.j<HKDLProfileConfiguration> jVar7, dl0.j<UserMinimumProfileProvider> jVar8, dl0.j<com.disney.wdpro.httpclient.a> jVar9) {
        return new w4(v4Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static AuthenticationManager c(v4 v4Var, Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, g20.a aVar, AuthenticationDataProvider authenticationDataProvider, HKDLProfileConfiguration hKDLProfileConfiguration, UserMinimumProfileProvider userMinimumProfileProvider, com.disney.wdpro.httpclient.a aVar2) {
        return (AuthenticationManager) dl0.i.e(v4Var.b(context, disneyAccountManager, authEnvironment, authenticationApiClient, aVar, authenticationDataProvider, hKDLProfileConfiguration, userMinimumProfileProvider, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthenticationManager get() {
        return c(this.module, (Context) this.contextProvider.get(), (DisneyAccountManager) this.disneyAccountManagerProvider.get(), (AuthEnvironment) this.environmentProvider.get(), (AuthenticationApiClient) this.authApiClientProvider.get(), (g20.a) this.authListenerProvider.get(), (AuthenticationDataProvider) this.authenticationDataProvider.get(), (HKDLProfileConfiguration) this.hKDLProfileConfigurationProvider.get(), (UserMinimumProfileProvider) this.userMinimumProfileProvider.get(), (com.disney.wdpro.httpclient.a) this.authAnalyticsHelperProvider.get());
    }
}
