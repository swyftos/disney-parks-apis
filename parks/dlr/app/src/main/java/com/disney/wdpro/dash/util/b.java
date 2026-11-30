package com.disney.wdpro.dash.util;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements tk0.e<a> {
    private final tk0.j<l0> ioDispatcherProvider;

    private b(tk0.j<l0> jVar) {
        this.ioDispatcherProvider = jVar;
    }

    public static b a(tk0.j<l0> jVar) {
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
