package com.disney.wdpro.dlr.di;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class t1 implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.park.viewmodels.c> modelProvider;
    private final a1 module;

    private t1(a1 a1Var, tk0.j<com.disney.wdpro.park.viewmodels.c> jVar) {
        this.module = a1Var;
        this.modelProvider = jVar;
    }

    public static t1 a(a1 a1Var, tk0.j<com.disney.wdpro.park.viewmodels.c> jVar) {
        return new t1(a1Var, jVar);
    }

    public static androidx.lifecycle.r1 c(a1 a1Var, com.disney.wdpro.park.viewmodels.c cVar) {
        return (androidx.lifecycle.r1) tk0.i.e(a1Var.u(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.park.viewmodels.c) this.modelProvider.get());
    }
}
