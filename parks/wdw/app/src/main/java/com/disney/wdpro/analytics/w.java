package com.disney.wdpro.analytics;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes13.dex */
public final class w implements jm0.e<t> {
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<v> pendingStoreProvider;

    private w(jm0.j<v> jVar, jm0.j<o> jVar2, jm0.j<l0> jVar3) {
        this.pendingStoreProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.ioDispatcherProvider = jVar3;
    }

    public static w a(jm0.j<v> jVar, jm0.j<o> jVar2, jm0.j<l0> jVar3) {
        return new w(jVar, jVar2, jVar3);
    }

    public static t c(v vVar, o oVar, l0 l0Var) {
        return new t(vVar, oVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((v) this.pendingStoreProvider.get(), (o) this.crashHelperProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
