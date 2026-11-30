package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class d3 implements jm0.e<gp.w> {
    private final w2 module;

    private d3(w2 w2Var) {
        this.module = w2Var;
    }

    public static d3 a(w2 w2Var) {
        return new d3(w2Var);
    }

    public static gp.w c(w2 w2Var) {
        return (gp.w) jm0.i.e(w2Var.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gp.w get() {
        return c(this.module);
    }
}
