package com.disney.wdpro.android.mdx.application.di;

import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public final class y3 implements jm0.e<List<gp.a0>> {
    private final k3 module;

    private y3(k3 k3Var) {
        this.module = k3Var;
    }

    public static y3 a(k3 k3Var) {
        return new y3(k3Var);
    }

    public static List<gp.a0> c(k3 k3Var) {
        return (List) jm0.i.e(k3Var.r());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<gp.a0> get() {
        return c(this.module);
    }
}
