package com.disney.wdpro.async_messaging.salesforce;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<com.disney.wdpro.httpclient.l> clientProvider;
    private final tk0.j<il.b> environmentProvider;
    private final tk0.j<l0> ioDispatcherProvider;

    private q(tk0.j<com.disney.wdpro.httpclient.l> jVar, tk0.j<l0> jVar2, tk0.j<il.b> jVar3) {
        this.clientProvider = jVar;
        this.ioDispatcherProvider = jVar2;
        this.environmentProvider = jVar3;
    }

    public static q a(tk0.j<com.disney.wdpro.httpclient.l> jVar, tk0.j<l0> jVar2, tk0.j<il.b> jVar3) {
        return new q(jVar, jVar2, jVar3);
    }

    public static p c(com.disney.wdpro.httpclient.l lVar, l0 l0Var, il.b bVar) {
        return new p(lVar, l0Var, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((com.disney.wdpro.httpclient.l) this.clientProvider.get(), (l0) this.ioDispatcherProvider.get(), (il.b) this.environmentProvider.get());
    }
}
