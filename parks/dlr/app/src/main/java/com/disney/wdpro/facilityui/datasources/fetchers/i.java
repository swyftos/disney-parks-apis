package com.disney.wdpro.facilityui.datasources.fetchers;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<l0> backgroundDispatcherProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;

    private i(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static i a(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<l0> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(com.disney.wdpro.facilityui.manager.n nVar, l0 l0Var) {
        return new h(nVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
