package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class b0 implements jm0.e<a0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<com.disney.wdpro.dash.flex.b> arcFlowProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<l0> coroutineDispatcherProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<j40.e> flexMapperProvider;
    private final jm0.j<d> hubCampaignAuxiliaryDataProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.p> segmentationHelperProvider;

    private b0(jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<com.disney.wdpro.park.helpers.p> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<d> jVar5, jm0.j<l0> jVar6, jm0.j<j40.e> jVar7, jm0.j<com.disney.wdpro.dash.flex.b> jVar8, jm0.j<com.disney.wdpro.analytics.o> jVar9, jm0.j<Context> jVar10) {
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

    public static b0 a(jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<com.disney.wdpro.park.helpers.p> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<d> jVar5, jm0.j<l0> jVar6, jm0.j<j40.e> jVar7, jm0.j<com.disney.wdpro.dash.flex.b> jVar8, jm0.j<com.disney.wdpro.analytics.o> jVar9, jm0.j<Context> jVar10) {
        return new b0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static a0 c(com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.park.helpers.p pVar, AuthenticationManager authenticationManager, d dVar, l0 l0Var, j40.e eVar, com.disney.wdpro.dash.flex.b bVar, com.disney.wdpro.analytics.o oVar, Context context) {
        return new a0(aVar, kVar, pVar, authenticationManager, dVar, l0Var, eVar, bVar, oVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        return c((com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.park.helpers.p) this.segmentationHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (d) this.hubCampaignAuxiliaryDataProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (j40.e) this.flexMapperProvider.get(), (com.disney.wdpro.dash.flex.b) this.arcFlowProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
