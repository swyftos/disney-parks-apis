package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class j3 implements jm0.e<com.disney.wdpro.park.dashboard.module.onboarding.j> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.g> guestStageManagerProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.dash.dao.l0> onboardingRepositoryProvider;

    private j3(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.dao.l0> jVar2, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.g> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.onboardingRepositoryProvider = jVar2;
        this.guestStageManagerProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static j3 a(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.dao.l0> jVar2, jm0.j<com.disney.wdpro.park.dashboard.module.onboarding.g> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new j3(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.park.dashboard.module.onboarding.j c(n1 n1Var, Context context, com.disney.wdpro.dash.dao.l0 l0Var, com.disney.wdpro.park.dashboard.module.onboarding.g gVar, com.disney.wdpro.commons.utils.a aVar) {
        return (com.disney.wdpro.park.dashboard.module.onboarding.j) jm0.i.e(n1Var.u0(context, l0Var, gVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.dashboard.module.onboarding.j get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dash.dao.l0) this.onboardingRepositoryProvider.get(), (com.disney.wdpro.park.dashboard.module.onboarding.g) this.guestStageManagerProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
