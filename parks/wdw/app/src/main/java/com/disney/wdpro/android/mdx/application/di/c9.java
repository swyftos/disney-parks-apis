package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class c9 implements jm0.e<zm.a> {
    private final b9 module;

    private c9(b9 b9Var) {
        this.module = b9Var;
    }

    public static c9 a(b9 b9Var) {
        return new c9(b9Var);
    }

    public static zm.a c(b9 b9Var) {
        return (zm.a) jm0.i.e(b9Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zm.a get() {
        return c(this.module);
    }
}
