package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class n implements tk0.e<m> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<d> clientCardSourcesProvider;
    private final tk0.j<l> onboardingManagerProvider;
    private final tk0.j<x> timeProvider;

    private n(tk0.j<com.disney.wdpro.commons.utils.a> jVar, tk0.j<l> jVar2, tk0.j<x> jVar3, tk0.j<d> jVar4) {
        this.appVersionUtilsProvider = jVar;
        this.onboardingManagerProvider = jVar2;
        this.timeProvider = jVar3;
        this.clientCardSourcesProvider = jVar4;
    }

    public static n a(tk0.j<com.disney.wdpro.commons.utils.a> jVar, tk0.j<l> jVar2, tk0.j<x> jVar3, tk0.j<d> jVar4) {
        return new n(jVar, jVar2, jVar3, jVar4);
    }

    public static m c(com.disney.wdpro.commons.utils.a aVar, l lVar, x xVar, d dVar) {
        return new m(aVar, lVar, xVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (l) this.onboardingManagerProvider.get(), (x) this.timeProvider.get(), (d) this.clientCardSourcesProvider.get());
    }
}
