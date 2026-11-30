package com.disney.wdpro.facilityui.datasources;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class u implements tk0.e<t> {
    private final tk0.j<l0> dispatcherProvider;
    private final tk0.j<yn.k> facilityCategoryRepositoryProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.k> facilityTypeContainerProvider;

    private u(tk0.j<yn.l> jVar, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar2, tk0.j<yn.k> jVar3, tk0.j<l0> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
        this.facilityCategoryRepositoryProvider = jVar3;
        this.dispatcherProvider = jVar4;
    }

    public static u a(tk0.j<yn.l> jVar, tk0.j<com.disney.wdpro.facilityui.manager.k> jVar2, tk0.j<yn.k> jVar3, tk0.j<l0> jVar4) {
        return new u(jVar, jVar2, jVar3, jVar4);
    }

    public static t c(yn.l lVar, com.disney.wdpro.facilityui.manager.k kVar, yn.k kVar2, l0 l0Var) {
        return new t(lVar, kVar, kVar2, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((yn.l) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.k) this.facilityTypeContainerProvider.get(), (yn.k) this.facilityCategoryRepositoryProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
