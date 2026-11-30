package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class j4 implements jm0.e<wo.b> {
    private final k3 module;

    private j4(k3 k3Var) {
        this.module = k3Var;
    }

    public static j4 a(k3 k3Var) {
        return new j4(k3Var);
    }

    public static wo.b c(k3 k3Var) {
        return (wo.b) jm0.i.e(k3Var.C());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wo.b get() {
        return c(this.module);
    }
}
