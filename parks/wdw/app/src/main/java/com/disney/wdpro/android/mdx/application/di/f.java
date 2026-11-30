package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;

/* JADX INFO: loaded from: classes32.dex */
public final class f implements jm0.e<Context> {
    private final d module;

    private f(d dVar) {
        this.module = dVar;
    }

    public static f a(d dVar) {
        return new f(dVar);
    }

    public static Context c(d dVar) {
        return (Context) jm0.i.e(dVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.module);
    }
}
