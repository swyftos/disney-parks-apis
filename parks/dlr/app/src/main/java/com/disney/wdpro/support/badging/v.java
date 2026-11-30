package com.disney.wdpro.support.badging;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class v implements tk0.e<u> {
    private final tk0.j<i> badgeCounterRepositoryProvider;
    private final tk0.j<l0> ioDispatcherProvider;

    private v(tk0.j<i> jVar, tk0.j<l0> jVar2) {
        this.badgeCounterRepositoryProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static v a(tk0.j<i> jVar, tk0.j<l0> jVar2) {
        return new v(jVar, jVar2);
    }

    public static u c(i iVar, l0 l0Var) {
        return new u(iVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((i) this.badgeCounterRepositoryProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
