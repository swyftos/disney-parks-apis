package com.disney.wdpro.facilityui.datasources.fetchers;

import com.disney.wdpro.facilityui.manager.p;
import com.squareup.otto.Bus;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<d> {
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<Bus> busProvider;
    private final jm0.j<p> facilityManagerProvider;

    private g(jm0.j<p> jVar, jm0.j<Bus> jVar2, jm0.j<l0> jVar3) {
        this.facilityManagerProvider = jVar;
        this.busProvider = jVar2;
        this.backgroundDispatcherProvider = jVar3;
    }

    public static g a(jm0.j<p> jVar, jm0.j<Bus> jVar2, jm0.j<l0> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static d c(p pVar, Bus bus, l0 l0Var) {
        return new d(pVar, bus, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((p) this.facilityManagerProvider.get(), (Bus) this.busProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
