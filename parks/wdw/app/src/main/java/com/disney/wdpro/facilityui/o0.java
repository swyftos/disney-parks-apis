package com.disney.wdpro.facilityui;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements jm0.e<String> {
    private final jm0.j<Context> ctxProvider;
    private final d module;

    private o0(d dVar, jm0.j<Context> jVar) {
        this.module = dVar;
        this.ctxProvider = jVar;
    }

    public static o0 a(d dVar, jm0.j<Context> jVar) {
        return new o0(dVar, jVar);
    }

    public static String c(d dVar, Context context) {
        return (String) jm0.i.e(dVar.L(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module, (Context) this.ctxProvider.get());
    }
}
