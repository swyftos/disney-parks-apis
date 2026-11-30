package com.disney.wdpro.park;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class a3 implements jm0.e<com.disney.wdpro.httpclient.l.b> {
    private final jm0.j<List<com.disney.wdpro.httpclient.v>> appSpecificInterceptorsProvider;
    private final jm0.j<com.disney.wdpro.httpclient.e> connectivityInterceptorProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> localeProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;
    private final jm0.j<n40.d> speedInterceptorProvider;

    private a3(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.commons.i18n.a> jVar2, jm0.j<n40.d> jVar3, jm0.j<com.disney.wdpro.commons.n> jVar4, jm0.j<Context> jVar5, jm0.j<com.disney.wdpro.httpclient.e> jVar6, jm0.j<List<com.disney.wdpro.httpclient.v>> jVar7, jm0.j<com.disney.wdpro.analytics.o> jVar8) {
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

    public static a3 a(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.commons.i18n.a> jVar2, jm0.j<n40.d> jVar3, jm0.j<com.disney.wdpro.commons.n> jVar4, jm0.j<Context> jVar5, jm0.j<com.disney.wdpro.httpclient.e> jVar6, jm0.j<List<com.disney.wdpro.httpclient.v>> jVar7, jm0.j<com.disney.wdpro.analytics.o> jVar8) {
        return new a3(n1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static com.disney.wdpro.httpclient.l.b c(n1 n1Var, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.i18n.a aVar, n40.d dVar, com.disney.wdpro.commons.n nVar, Context context, com.disney.wdpro.httpclient.e eVar, List<com.disney.wdpro.httpclient.v> list, com.disney.wdpro.analytics.o oVar) {
        return (com.disney.wdpro.httpclient.l.b) jm0.i.e(n1Var.l0(uVar, aVar, dVar, nVar, context, eVar, list, oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.httpclient.l.b get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.i18n.a) this.localeProvider.get(), (n40.d) this.speedInterceptorProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.e) this.connectivityInterceptorProvider.get(), (List) this.appSpecificInterceptorsProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
