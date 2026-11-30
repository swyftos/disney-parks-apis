package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class x0 implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.park.viewmodels.c> modelProvider;
    private final m0 module;

    private x0(m0 m0Var, jm0.j<com.disney.wdpro.park.viewmodels.c> jVar) {
        this.module = m0Var;
        this.modelProvider = jVar;
    }

    public static x0 a(m0 m0Var, jm0.j<com.disney.wdpro.park.viewmodels.c> jVar) {
        return new x0(m0Var, jVar);
    }

    public static androidx.lifecycle.r1 c(m0 m0Var, com.disney.wdpro.park.viewmodels.c cVar) {
        return (androidx.lifecycle.r1) jm0.i.e(m0Var.o(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.park.viewmodels.c) this.modelProvider.get());
    }
}
