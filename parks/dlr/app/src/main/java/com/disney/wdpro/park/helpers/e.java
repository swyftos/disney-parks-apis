package com.disney.wdpro.park.helpers;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class e implements tk0.e<d> {
    private final tk0.j<yn.a> analyticsWatcherRepositoryProvider;
    private final tk0.j<l0> dispatcherProvider;

    private e(tk0.j<yn.a> jVar, tk0.j<l0> jVar2) {
        this.analyticsWatcherRepositoryProvider = jVar;
        this.dispatcherProvider = jVar2;
    }

    public static e a(tk0.j<yn.a> jVar, tk0.j<l0> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(yn.a aVar, l0 l0Var) {
        return new d(aVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((yn.a) this.analyticsWatcherRepositoryProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
