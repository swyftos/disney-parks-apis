package com.disney.wdpro.android.mdx.application.di;

import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public final class n3 implements jm0.e<List<gp.w>> {
    private final k3 module;

    private n3(k3 k3Var) {
        this.module = k3Var;
    }

    public static n3 a(k3 k3Var) {
        return new n3(k3Var);
    }

    public static List<gp.w> c(k3 k3Var) {
        return (List) jm0.i.e(k3Var.g());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<gp.w> get() {
        return c(this.module);
    }
}
