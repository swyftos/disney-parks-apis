package com.disney.wdpro.support.di;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public final class g implements jm0.e<com.disney.wdpro.commons.deeplink.c0> {
    private final jm0.j<Context> contextProvider;
    private final c module;

    private g(c cVar, jm0.j<Context> jVar) {
        this.module = cVar;
        this.contextProvider = jVar;
    }

    public static g a(c cVar, jm0.j<Context> jVar) {
        return new g(cVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.c0 c(c cVar, Context context) {
        return (com.disney.wdpro.commons.deeplink.c0) jm0.i.e(cVar.d(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.c0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
