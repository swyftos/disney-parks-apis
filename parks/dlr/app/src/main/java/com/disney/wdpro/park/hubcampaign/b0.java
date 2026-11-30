package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b0 implements tk0.e<a0> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.dash.flex.b> arcFlowProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<l0> coroutineDispatcherProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<v30.e> flexMapperProvider;
    private final tk0.j<d> hubCampaignAuxiliaryDataProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.p> segmentationHelperProvider;

    private b0(tk0.j<com.disney.wdpro.commons.utils.a> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.park.helpers.p> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<d> jVar5, tk0.j<l0> jVar6, tk0.j<v30.e> jVar7, tk0.j<com.disney.wdpro.dash.flex.b> jVar8, tk0.j<com.disney.wdpro.analytics.o> jVar9, tk0.j<Context> jVar10) {
        this.appVersionUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.segmentationHelperProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.hubCampaignAuxiliaryDataProvider = jVar5;
        this.coroutineDispatcherProvider = jVar6;
        this.flexMapperProvider = jVar7;
        this.arcFlowProvider = jVar8;
        this.crashHelperProvider = jVar9;
        this.contextProvider = jVar10;
    }

    public static b0 a(tk0.j<com.disney.wdpro.commons.utils.a> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.park.helpers.p> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<d> jVar5, tk0.j<l0> jVar6, tk0.j<v30.e> jVar7, tk0.j<com.disney.wdpro.dash.flex.b> jVar8, tk0.j<com.disney.wdpro.analytics.o> jVar9, tk0.j<Context> jVar10) {
        return new b0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static a0 c(com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.park.helpers.p pVar, com.disney.wdpro.httpclient.authentication.f fVar, d dVar, l0 l0Var, v30.e eVar, com.disney.wdpro.dash.flex.b bVar, com.disney.wdpro.analytics.o oVar, Context context) {
        return new a0(aVar, kVar, pVar, fVar, dVar, l0Var, eVar, bVar, oVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c((com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.park.helpers.p) this.segmentationHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (d) this.hubCampaignAuxiliaryDataProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (v30.e) this.flexMapperProvider.get(), (com.disney.wdpro.dash.flex.b) this.arcFlowProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
