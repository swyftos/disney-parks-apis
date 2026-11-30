package com.disney.wdpro.lambdareportinglib.di;

import jm0.i;
import jm0.j;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements jm0.e<p0> {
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
