package com.disney.wdpro.facilityui.datasources.fetchers;

import com.disney.wdpro.facilityui.manager.p;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements jm0.e<j> {
    private final jm0.j<l0> backgroundDispatcherProvider;
    private final jm0.j<p> facilityManagerProvider;

    private k(jm0.j<p> jVar, jm0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static k a(jm0.j<p> jVar, jm0.j<l0> jVar2) {
        return new k(jVar, jVar2);
    }

    public static j c(p pVar, l0 l0Var) {
        return new j(pVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((p) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
