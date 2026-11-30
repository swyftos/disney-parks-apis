package com.disney.wdpro.dash.util;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes35.dex */
public final class b implements jm0.e<a> {
    private final jm0.j<l0> ioDispatcherProvider;

    private b(jm0.j<l0> jVar) {
        this.ioDispatcherProvider = jVar;
    }

    public static b a(jm0.j<l0> jVar) {
        return new b(jVar);
    }

    public static a c(l0 l0Var) {
        return new a(l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((l0) this.ioDispatcherProvider.get());
    }
}
