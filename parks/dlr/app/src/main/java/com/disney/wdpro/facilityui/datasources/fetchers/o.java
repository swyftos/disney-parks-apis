package com.disney.wdpro.facilityui.datasources.fetchers;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<l0> backgroundDispatcherProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;

    private o(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static o a(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<l0> jVar2) {
        return new o(jVar, jVar2);
    }

    public static n c(com.disney.wdpro.facilityui.manager.n nVar, l0 l0Var) {
        return new n(nVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
