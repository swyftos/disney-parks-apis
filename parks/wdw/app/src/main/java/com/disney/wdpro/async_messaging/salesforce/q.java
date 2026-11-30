package com.disney.wdpro.async_messaging.salesforce;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes33.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<com.disney.wdpro.httpclient.l> clientProvider;
    private final jm0.j<bm.b> environmentProvider;
    private final jm0.j<l0> ioDispatcherProvider;

    private q(jm0.j<com.disney.wdpro.httpclient.l> jVar, jm0.j<l0> jVar2, jm0.j<bm.b> jVar3) {
        this.clientProvider = jVar;
        this.ioDispatcherProvider = jVar2;
        this.environmentProvider = jVar3;
    }

    public static q a(jm0.j<com.disney.wdpro.httpclient.l> jVar, jm0.j<l0> jVar2, jm0.j<bm.b> jVar3) {
        return new q(jVar, jVar2, jVar3);
    }

    public static p c(com.disney.wdpro.httpclient.l lVar, l0 l0Var, bm.b bVar) {
        return new p(lVar, l0Var, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((com.disney.wdpro.httpclient.l) this.clientProvider.get(), (l0) this.ioDispatcherProvider.get(), (bm.b) this.environmentProvider.get());
    }
}
