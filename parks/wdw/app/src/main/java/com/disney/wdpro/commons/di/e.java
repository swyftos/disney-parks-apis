package com.disney.wdpro.commons.di;

import android.content.Context;

/* JADX INFO: loaded from: classes35.dex */
public final class e implements jm0.e<kb0.b> {
    private final jm0.j<Context> contextProvider;

    private e(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static e a(jm0.j<Context> jVar) {
        return new e(jVar);
    }

    public static kb0.b c(Context context) {
        return (kb0.b) jm0.i.e(c.b(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kb0.b get() {
        return c((Context) this.contextProvider.get());
    }
}
