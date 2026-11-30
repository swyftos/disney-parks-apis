package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class k1 implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.a> managerProvider;
    private final m0 module;

    private k1(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.a> jVar) {
        this.module = m0Var;
        this.managerProvider = jVar;
    }

    public static k1 a(m0 m0Var, jm0.j<com.disney.wdpro.android.mdx.dashboard.commands.a> jVar) {
        return new k1(m0Var, jVar);
    }

    public static androidx.lifecycle.r1 c(m0 m0Var, com.disney.wdpro.android.mdx.dashboard.commands.a aVar) {
        return (androidx.lifecycle.r1) jm0.i.e(m0Var.B(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.android.mdx.dashboard.commands.a) this.managerProvider.get());
    }
}
