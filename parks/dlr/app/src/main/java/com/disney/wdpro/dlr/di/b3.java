package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b3 implements tk0.e<ho.b> {
    private final a1 module;

    private b3(a1 a1Var) {
        this.module = a1Var;
    }

    public static b3 a(a1 a1Var) {
        return new b3(a1Var);
    }

    public static ho.b c(a1 a1Var) {
        return (ho.b) tk0.i.e(a1Var.c0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ho.b get() {
        return c(this.module);
    }
}
