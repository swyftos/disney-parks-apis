package com.disney.wdpro.facilityui.datasources.fetchers;

import com.disney.wdpro.facilityui.manager.p;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements jm0.e<h> {
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<p> facilityManagerProvider;

    private i(jm0.j<p> jVar, jm0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static i a(jm0.j<p> jVar, jm0.j<l0> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(p pVar, l0 l0Var) {
        return new h(pVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((p) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
