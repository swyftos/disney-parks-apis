package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o4 implements tk0.e<com.disney.wdpro.httpclient.authentication.f> {
    private final tk0.j<com.disney.wdpro.httpclient.a> authAnalyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.c> authApiClientProvider;
    private final tk0.j<y30.a> authListenerProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.e> authenticationDataProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.h> disneyAccountManagerProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.b> environmentProvider;
    private final n4 module;
    private final tk0.j<UserMinimumProfileProvider> userMinimumProfileProvider;

    private o4(n4 n4Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.h> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.b> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.c> jVar4, tk0.j<y30.a> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.e> jVar6, tk0.j<UserMinimumProfileProvider> jVar7, tk0.j<com.disney.wdpro.httpclient.a> jVar8) {
        this.module = n4Var;
        this.contextProvider = jVar;
        this.disneyAccountManagerProvider = jVar2;
        this.environmentProvider = jVar3;
        this.authApiClientProvider = jVar4;
        this.authListenerProvider = jVar5;
        this.authenticationDataProvider = jVar6;
        this.userMinimumProfileProvider = jVar7;
        this.authAnalyticsHelperProvider = jVar8;
    }

    public static o4 a(n4 n4Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.h> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.b> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.c> jVar4, tk0.j<y30.a> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.e> jVar6, tk0.j<UserMinimumProfileProvider> jVar7, tk0.j<com.disney.wdpro.httpclient.a> jVar8) {
        return new o4(n4Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static com.disney.wdpro.httpclient.authentication.f c(n4 n4Var, Context context, com.disney.wdpro.httpclient.authentication.h hVar, com.disney.wdpro.httpclient.authentication.b bVar, com.disney.wdpro.httpclient.authentication.c cVar, y30.a aVar, com.disney.wdpro.httpclient.authentication.e eVar, UserMinimumProfileProvider userMinimumProfileProvider, com.disney.wdpro.httpclient.a aVar2) {
        return (com.disney.wdpro.httpclient.authentication.f) tk0.i.e(n4Var.b(context, hVar, bVar, cVar, aVar, eVar, userMinimumProfileProvider, aVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.authentication.f get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.authentication.h) this.disneyAccountManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.b) this.environmentProvider.get(), (com.disney.wdpro.httpclient.authentication.c) this.authApiClientProvider.get(), (y30.a) this.authListenerProvider.get(), (com.disney.wdpro.httpclient.authentication.e) this.authenticationDataProvider.get(), (UserMinimumProfileProvider) this.userMinimumProfileProvider.get(), (com.disney.wdpro.httpclient.a) this.authAnalyticsHelperProvider.get());
    }
}
