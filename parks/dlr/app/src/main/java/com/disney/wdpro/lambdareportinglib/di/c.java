package com.disney.wdpro.lambdareportinglib.di;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.p0;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class c implements tk0.e<p0> {
    private final j<CoroutineContext> coroutineContextProvider;
    private final a module;

    private c(a aVar, j<CoroutineContext> jVar) {
        this.module = aVar;
        this.coroutineContextProvider = jVar;
    }

    public static c a(a aVar, j<CoroutineContext> jVar) {
        return new c(aVar, jVar);
    }

    public static p0 c(a aVar, CoroutineContext coroutineContext) {
        return (p0) i.e(aVar.b(coroutineContext));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p0 get() {
        return c(this.module, (CoroutineContext) this.coroutineContextProvider.get());
    }
}
