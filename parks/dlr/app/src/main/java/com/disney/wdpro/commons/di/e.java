package com.disney.wdpro.commons.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<ca0.b> {
    private final tk0.j<Context> contextProvider;

    private e(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static e a(tk0.j<Context> jVar) {
        return new e(jVar);
    }

    public static ca0.b c(Context context) {
        return (ca0.b) tk0.i.e(c.b(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ca0.b get() {
        return c((Context) this.contextProvider.get());
    }
}
