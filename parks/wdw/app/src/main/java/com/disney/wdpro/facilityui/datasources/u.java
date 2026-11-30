package com.disney.wdpro.facilityui.datasources;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements jm0.e<t> {
    private final jm0.j<l0> dispatcherProvider;
    private final jm0.j<oo.l> facilityCategoryRepositoryProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;

    private u(jm0.j<oo.m> jVar, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar2, jm0.j<oo.l> jVar3, jm0.j<l0> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.facilityCategoryRepositoryProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static u a(jm0.j<oo.m> jVar, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar2, jm0.j<oo.l> jVar3, jm0.j<l0> jVar4) {
        return new u(jVar, jVar2, jVar3, jVar4);
    }

    public static t c(oo.m mVar, com.disney.wdpro.facilityui.manager.m mVar2, oo.l lVar, l0 l0Var) {
        return new t(mVar, mVar2, lVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((oo.m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (oo.l) this.facilityCategoryRepositoryProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
