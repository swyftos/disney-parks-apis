package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class s4 implements jm0.e<gp.z> {
    private final k3 module;

    private s4(k3 k3Var) {
        this.module = k3Var;
    }

    public static s4 a(k3 k3Var) {
        return new s4(k3Var);
    }

    public static gp.z c(k3 k3Var) {
        return (gp.z) jm0.i.e(k3Var.L());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gp.z get() {
        return c(this.module);
    }
}
