package com.disney.wdpro.park;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b3 implements tk0.e<com.disney.wdpro.httpclient.l.b> {
    private final tk0.j<List<com.disney.wdpro.httpclient.w>> appSpecificInterceptorsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.e> connectivityInterceptorProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> localeProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;
    private final tk0.j<z30.d> speedInterceptorProvider;

    private b3(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<com.disney.wdpro.commons.i18n.a> jVar2, tk0.j<z30.d> jVar3, tk0.j<com.disney.wdpro.commons.n> jVar4, tk0.j<Context> jVar5, tk0.j<com.disney.wdpro.httpclient.e> jVar6, tk0.j<List<com.disney.wdpro.httpclient.w>> jVar7, tk0.j<com.disney.wdpro.analytics.o> jVar8) {
        this.module = n1Var;
        this.secretConfigProvider = jVar;
        this.localeProvider = jVar2;
        this.speedInterceptorProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.contextProvider = jVar5;
        this.connectivityInterceptorProvider = jVar6;
        this.appSpecificInterceptorsProvider = jVar7;
        this.crashHelperProvider = jVar8;
    }

    public static b3 a(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<com.disney.wdpro.commons.i18n.a> jVar2, tk0.j<z30.d> jVar3, tk0.j<com.disney.wdpro.commons.n> jVar4, tk0.j<Context> jVar5, tk0.j<com.disney.wdpro.httpclient.e> jVar6, tk0.j<List<com.disney.wdpro.httpclient.w>> jVar7, tk0.j<com.disney.wdpro.analytics.o> jVar8) {
        return new b3(n1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static com.disney.wdpro.httpclient.l.b c(n1 n1Var, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.i18n.a aVar, z30.d dVar, com.disney.wdpro.commons.n nVar, Context context, com.disney.wdpro.httpclient.e eVar, List<com.disney.wdpro.httpclient.w> list, com.disney.wdpro.analytics.o oVar) {
        return (com.disney.wdpro.httpclient.l.b) tk0.i.e(n1Var.m0(uVar, aVar, dVar, nVar, context, eVar, list, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.l.b get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.i18n.a) this.localeProvider.get(), (z30.d) this.speedInterceptorProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.e) this.connectivityInterceptorProvider.get(), (List) this.appSpecificInterceptorsProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
