package com.disney.wdpro.park.helpers;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<oo.a> analyticsWatcherRepositoryProvider;
    private final jm0.j<l0> dispatcherProvider;

    private e(jm0.j<oo.a> jVar, jm0.j<l0> jVar2) {
        this.analyticsWatcherRepositoryProvider = jVar;
        this.dispatcherProvider = jVar2;
    }

    public static e a(jm0.j<oo.a> jVar, jm0.j<l0> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(oo.a aVar, l0 l0Var) {
        return new d(aVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((oo.a) this.analyticsWatcherRepositoryProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
