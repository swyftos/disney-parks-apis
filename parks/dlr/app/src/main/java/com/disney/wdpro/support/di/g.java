package com.disney.wdpro.support.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class g implements tk0.e<com.disney.wdpro.commons.deeplink.a0> {
    private final tk0.j<Context> contextProvider;
    private final c module;

    private g(c cVar, tk0.j<Context> jVar) {
        this.module = cVar;
        this.contextProvider = jVar;
    }

    public static g a(c cVar, tk0.j<Context> jVar) {
        return new g(cVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.a0 c(c cVar, Context context) {
        return (com.disney.wdpro.commons.deeplink.a0) tk0.i.e(cVar.d(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.a0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
