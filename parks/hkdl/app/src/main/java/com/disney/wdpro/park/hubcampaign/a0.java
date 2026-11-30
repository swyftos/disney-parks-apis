package com.disney.wdpro.park.hubcampaign;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a0 implements dl0.e<z> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<jp.b> arcFlowProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l0> coroutineDispatcherProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<c20.e> flexMapperProvider;
    private final dl0.j<d> hubCampaignAuxiliaryDataProvider;
    private final dl0.j<e20.p> segmentationHelperProvider;

    private a0(dl0.j<bp.a> jVar, dl0.j<qm.j> jVar2, dl0.j<e20.p> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<d> jVar5, dl0.j<l0> jVar6, dl0.j<c20.e> jVar7, dl0.j<jp.b> jVar8, dl0.j<qm.n> jVar9, dl0.j<Context> jVar10) {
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

    public static a0 a(dl0.j<bp.a> jVar, dl0.j<qm.j> jVar2, dl0.j<e20.p> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<d> jVar5, dl0.j<l0> jVar6, dl0.j<c20.e> jVar7, dl0.j<jp.b> jVar8, dl0.j<qm.n> jVar9, dl0.j<Context> jVar10) {
        return new a0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static z c(bp.a aVar, qm.j jVar, e20.p pVar, AuthenticationManager authenticationManager, d dVar, l0 l0Var, c20.e eVar, jp.b bVar, qm.n nVar, Context context) {
        return new z(aVar, jVar, pVar, authenticationManager, dVar, l0Var, eVar, bVar, nVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((bp.a) this.appVersionUtilsProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (e20.p) this.segmentationHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (d) this.hubCampaignAuxiliaryDataProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (c20.e) this.flexMapperProvider.get(), (jp.b) this.arcFlowProvider.get(), (qm.n) this.crashHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
