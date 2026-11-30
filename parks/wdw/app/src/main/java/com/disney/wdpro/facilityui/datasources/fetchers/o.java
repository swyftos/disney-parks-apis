package com.disney.wdpro.facilityui.datasources.fetchers;

import com.disney.wdpro.facilityui.manager.p;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<p> facilityManagerProvider;

    private o(jm0.j<p> jVar, jm0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static o a(jm0.j<p> jVar, jm0.j<l0> jVar2) {
        return new o(jVar, jVar2);
    }

    public static n c(p pVar, l0 l0Var) {
        return new n(pVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((p) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
