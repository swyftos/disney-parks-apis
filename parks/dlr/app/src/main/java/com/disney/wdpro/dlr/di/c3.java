package com.disney.wdpro.dlr.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c3 implements tk0.e<Context> {
    private final a1 module;

    private c3(a1 a1Var) {
        this.module = a1Var;
    }

    public static c3 a(a1 a1Var) {
        return new c3(a1Var);
    }

    public static Context c(a1 a1Var) {
        return (Context) tk0.i.e(a1Var.d0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.module);
    }
}
