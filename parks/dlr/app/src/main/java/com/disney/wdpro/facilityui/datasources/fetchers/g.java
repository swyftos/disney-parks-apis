package com.disney.wdpro.facilityui.datasources.fetchers;

import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class g implements tk0.e<d> {
    private final tk0.j<l0> backgroundDispatcherProvider;
    private final tk0.j<Bus> busProvider;
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityManagerProvider;

    private g(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<Bus> jVar2, tk0.j<l0> jVar3) {
        this.facilityManagerProvider = jVar;
        this.busProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
    }

    public static g a(tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<Bus> jVar2, tk0.j<l0> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static d c(com.disney.wdpro.facilityui.manager.n nVar, Bus bus, l0 l0Var) {
        return new d(nVar, bus, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((com.disney.wdpro.facilityui.manager.n) this.facilityManagerProvider.get(), (Bus) this.busProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
