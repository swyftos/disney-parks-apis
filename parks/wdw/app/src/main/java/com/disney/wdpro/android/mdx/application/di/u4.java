package com.disney.wdpro.android.mdx.application.di;

import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public final class u4 implements jm0.e<List<gp.b0>> {
    private final k3 module;

    private u4(k3 k3Var) {
        this.module = k3Var;
    }

    public static u4 a(k3 k3Var) {
        return new u4(k3Var);
    }

    public static List<gp.b0> c(k3 k3Var) {
        return (List) jm0.i.e(k3Var.N());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<gp.b0> get() {
        return c(this.module);
    }
}
