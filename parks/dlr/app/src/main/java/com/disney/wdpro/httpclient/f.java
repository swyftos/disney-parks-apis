package com.disney.wdpro.httpclient;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<Context> contextProvider;

    private f(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static f a(tk0.j<Context> jVar) {
        return new f(jVar);
    }

    public static e c(Context context) {
        return new e(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.contextProvider.get());
    }
}
