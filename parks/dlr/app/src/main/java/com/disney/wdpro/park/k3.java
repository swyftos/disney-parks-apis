package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k3 implements tk0.e<com.disney.wdpro.park.dashboard.module.onboarding.l> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.i> guestStageManagerProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.dash.dao.j0> onboardingRepositoryProvider;

    private k3(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.dao.j0> jVar2, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.i> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.onboardingRepositoryProvider = jVar2;
        this.guestStageManagerProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static k3 a(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.dao.j0> jVar2, tk0.j<com.disney.wdpro.park.dashboard.module.onboarding.i> jVar3, tk0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new k3(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.l c(n1 n1Var, Context context, com.disney.wdpro.dash.dao.j0 j0Var, com.disney.wdpro.park.dashboard.module.onboarding.i iVar, com.disney.wdpro.commons.utils.a aVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.l) tk0.i.e(n1Var.v0(context, j0Var, iVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.l get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dash.dao.j0) this.onboardingRepositoryProvider.get(), (com.disney.wdpro.park.dashboard.module.onboarding.i) this.guestStageManagerProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
