package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: classes22.dex */
public final class l implements jm0.e<k> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<d> clientCardSourcesProvider;
    private final jm0.j<j> onboardingManagerProvider;
    private final jm0.j<x> timeProvider;

    private l(jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<j> jVar2, jm0.j<x> jVar3, jm0.j<d> jVar4) {
        this.appVersionUtilsProvider = jVar;
        this.onboardingManagerProvider = jVar2;
        this.timeProvider = jVar3;
        this.clientCardSourcesProvider = jVar4;
    }

    public static l a(jm0.j<com.disney.wdpro.commons.utils.a> jVar, jm0.j<j> jVar2, jm0.j<x> jVar3, jm0.j<d> jVar4) {
        return new l(jVar, jVar2, jVar3, jVar4);
    }

    public static k c(com.disney.wdpro.commons.utils.a aVar, j jVar, x xVar, d dVar) {
        return new k(aVar, jVar, xVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (j) this.onboardingManagerProvider.get(), (x) this.timeProvider.get(), (d) this.clientCardSourcesProvider.get());
    }
}
