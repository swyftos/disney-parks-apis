package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class b5 implements jm0.e<com.disney.wdpro.park.tutorial.a> {
    private final a5 module;

    private b5(a5 a5Var) {
        this.module = a5Var;
    }

    public static b5 a(a5 a5Var) {
        return new b5(a5Var);
    }

    public static com.disney.wdpro.park.tutorial.a c(a5 a5Var) {
        return (com.disney.wdpro.park.tutorial.a) jm0.i.e(a5Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.tutorial.a get() {
        return c(this.module);
    }
}
