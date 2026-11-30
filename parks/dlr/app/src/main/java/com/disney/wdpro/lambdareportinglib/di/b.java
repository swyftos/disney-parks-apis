package com.disney.wdpro.lambdareportinglib.di;

import kotlin.coroutines.CoroutineContext;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class b implements tk0.e<CoroutineContext> {
    private final a module;

    private b(a aVar) {
        this.module = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static CoroutineContext c(a aVar) {
        return (CoroutineContext) i.e(aVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoroutineContext get() {
        return c(this.module);
    }
}
