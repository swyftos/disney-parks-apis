package com.disney.wdpro.httpclient;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<Context> contextProvider;

    private f(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static f a(jm0.j<Context> jVar) {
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
